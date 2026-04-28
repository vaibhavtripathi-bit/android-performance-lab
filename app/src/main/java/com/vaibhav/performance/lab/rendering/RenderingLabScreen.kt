package com.vaibhav.performance.lab.rendering

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.dp
import androidx.tracing.trace
import kotlinx.coroutines.delay

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun RenderingLabScreen(mode: RenderingMode) {
    MaterialTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .semantics { testTagsAsResourceId = true },
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = if (mode == RenderingMode.Bad) "Janky rendering" else "Optimized rendering",
                    style = MaterialTheme.typography.headlineSmall,
                )
                Text(
                    text = if (mode == RenderingMode.Bad) {
                        "The visible rows do expensive work during frequent recomposition."
                    } else {
                        "The list uses stable data and keeps fast-changing state out of row composition."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                )
                if (mode == RenderingMode.Bad) {
                    BadRenderingList()
                } else {
                    OptimizedRenderingList()
                }
            }
        }
    }
}

@Composable
private fun BadRenderingList() {
    var frameTick by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            frameTick++
            delay(16)
        }
    }

    LazyColumn(
        modifier = Modifier.testTag("rendering_list"),
        contentPadding = PaddingValues(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(300) { index ->
            val score = expensiveRowScore(index, frameTick)
            RenderingRow(
                title = "Janky row $index",
                detail = "score=$score tick=$frameTick",
            )
        }
    }
}

@Composable
private fun OptimizedRenderingList() {
    val rows = remember {
        List(300) { index ->
            RenderingRowModel(
                id = index,
                title = "Optimized row $index",
                detail = "precomputed=${cheapRowScore(index)}",
            )
        }
    }

    LazyColumn(
        modifier = Modifier.testTag("rendering_list"),
        contentPadding = PaddingValues(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(
            items = rows,
            key = { it.id },
        ) { row ->
            RenderingRow(
                title = row.title,
                detail = row.detail,
            )
        }
    }
}

@Composable
private fun RenderingRow(
    title: String,
    detail: String,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.small,
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

private fun expensiveRowScore(index: Int, frameTick: Int): Long = trace("bad_rendering_row_score") {
    var score = 0L
    repeat(7_500) { step ->
        score += ((index + 1) * (frameTick + 1) * (step + 3)) % 97
    }
    score
}

private fun cheapRowScore(index: Int): Long {
    return ((index + 1) * 97L) % 10_000L
}

@Immutable
private data class RenderingRowModel(
    val id: Int,
    val title: String,
    val detail: String,
)
