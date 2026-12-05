## The task

Split a message into parts that each end with a suffix `"<a/b>"` (part `a` of `b`). Every part, suffix included, must
have length exactly `limit`, except the last, which may be shorter. Use as few parts as possible; return `[]` if it is
impossible.

## Background

**The suffix length depends on the number of parts.** With `k` parts, part `a` can carry
`limit − 3 − digits(a) − digits(k)` letters (3 counts `<`, `/` and `>`).

**Try `k = 1, 2, 3, …`** and keep a running total of `digits(1) + … + digits(k)`. Then `k` parts carry
`k · (limit − 3 − digits(k)) − (that total)` letters. The first `k` where this reaches the message length is the answer;
cut the message accordingly. If even the suffix alone fills a part, no larger `k` can work either.

## Approaches

### 1. Try part counts k = 1, 2, 3, ...: part a carries the suffix '<a/k>', so it holds limit - 3 - digits(a) - digits(k) letters; keep the running total of those capacities and stop at the first k that fits the message; then cut

**Complexity.** O(n log n).

<!-- code: grow_part_count -->

## The general form

*When the overhead depends on the count: try counts in order, with a running total of capacity.*

- 2468 Split Message Based on Limit.
- 68 Text Justification.

## Edge cases

- The suffix leaves no room (empty list).
- The part count gains a digit (9 → 10).

## Related problems

- 68.
