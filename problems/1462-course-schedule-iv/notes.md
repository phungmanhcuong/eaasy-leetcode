## The task

Some courses must be taken before others (`[a, b]` means `a` before `b`). Prerequisites chain: if `a` is
before `b` and `b` before `c`, then `a` is before `c`. Answer many questions "must `u` come before `v`?".

## Background

**Precompute every answer once.** With at most 100 courses there are only 10,000 pairs, so build a full
yes/no table and then answer each question by looking it up.

**Building the table (the Floyd-Warshall idea).** Go through the courses one at a time as a possible "middle"
step. If `a` must come before `mid`, and `mid` before `b`, then `a` comes before `b`. After every course has
been the middle, all chains are covered. O(n³) = 10⁶ steps.

**Alternative:** run a BFS from each course to see what it reaches: O(n · (n + edges)).

**Related:** 207 and 210 (course schedule), 399, 1334.

## Approaches

### 1. Build a table reach[a][b] (a must come before b) with Floyd-Warshall style closure; answer each query by looking it up

**Complexity.** O(n³ + q) time, O(n²) space.

<!-- code: closure_table -->

## The general form

*Many "can a reach b?" questions on a small graph: precompute the full reachability table.*

- 1462 Course Schedule IV.
- 399 Evaluate Division.
- 1334 Find the City With the Smallest Number of Neighbors.

## Edge cases

- No prerequisites (all false).
- Long chains.

## Related problems

- 207, 399.
