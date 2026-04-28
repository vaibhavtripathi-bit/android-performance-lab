# Branching Strategy

Use one branch per performance topic. Keep each branch small enough that the before/after measurement is obvious.

## Branch Pattern

- `main`: stable scaffold, shared docs, shared helpers.
- `lab/<topic>`: one performance area with bad case, optimized case, benchmark, and docs.
- `fix/<topic-detail>`: optional short-lived branch when a lab needs a specific fix.

## Commit Pattern

Prefer commits that tell the learning story:

1. Add reproducible bad case.
2. Add benchmark/profiling notes.
3. Add optimized implementation.
4. Record measurement result.

That commit history makes Git itself useful as a learning artifact.
