## The task

You can move from building `i` to building `j` if `i < j` and `heights[i] < heights[j]`. For each query `(a, b)`, return the
leftmost building where Alice (at `a`) and Bob (at `b`) can both end up, or −1.

## Background

**Easy cases.** Let `a ≤ b`.

- If `a = b`, they are already together.
- If `heights[a] < heights[b]`, Alice can walk straight to `b`.

**Otherwise** they must meet further right, at the first building after `b` that is taller than `heights[a]` (which is at least
`heights[b]`).

**Answer all of those at once.** Walk through the buildings from left to right. Keep the waiting queries in a min-heap, ordered by
the height they need. At each building, every waiting query that needs less than its height is answered here. A query starts
waiting right after its building `b`.

## Approaches

### 1. Easy cases first: same building, or the right one is already taller; otherwise the meeting point is the first building to the right of b that is taller than both; walk left to right with a min-heap of waiting queries keyed by the height they need

**Complexity.** O((n + q) log q).

<!-- code: waiting_heap -->

## The general form

*"First position to the right with a value above X", for many queries: answer them offline with a heap of waiting queries (or a
monotonic stack plus binary search).*

- 2940 Find Building Where Alice and Bob Can Meet.
- 496 Next Greater Element I.

## Edge cases

- `a = b`.
- No taller building to the right (−1).

## Related problems

- 496.
