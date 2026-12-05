## The task

Alice has `n` candies (n even) of various types and may eat only `n / 2` of them. Return the maximum number of
**different types** she can eat.

## Background

**The answer is the smaller of two obvious upper bounds.**

- She eats `n / 2` candies, so at most `n / 2` types.
- Only `d` distinct types exist, so at most `d` types.

Both bounds are attainable together: pick one candy of each of `min(d, n/2)` types, and fill up with anything.
So the answer is `min(d, n / 2)`. No optimisation, no search.

**The pattern: find independent upper bounds, show that the smaller is reachable.** Many "maximum number of …"
questions end this way (1657-style feasibility checks, 2126, bipartite-looking problems that are really
counting).

**Counting distinct values:** a hash set (O(n)), or sort and count the positions where the value changes
(O(n log n), no extra structure), or a boolean array when the value range is small (here −10⁵ … 10⁵).

## Approaches

### 1. min(number of distinct types, n / 2)

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: distinct_vs_half -->

### 2. Sort and count the changes of value

**Complexity.** O(n log n) time.

**Choose it when** no hash set is wanted.

<!-- code: sort_and_count -->

## The general form

*Count distinct values, then combine with a capacity:*

- 575 Distribute Candies.
- 217 Contains Duplicate, 1207 Unique Number of Occurrences (distinct counts).
- 1481 Least Number of Unique Integers after K Removals (remove the rarest first).
- 2206, 1296 (feasibility by counts).
- 409 Longest Palindrome (pairs and one centre: another "count, then bound").

## Edge cases

- One type only.
- All candies different.
- Exactly `n / 2` distinct types.

## Related problems

- 217 Contains Duplicate, 1481, 1207 Unique Number of Occurrences, 455 Assign Cookies.
