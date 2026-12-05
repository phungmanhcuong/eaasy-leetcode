## The task

An array of length `2n` contains `n + 1` distinct values; one of them occurs exactly `n` times (so all the
others occur once). Return that value.

## Background

**It is the only duplicate.** Since every other value occurs once, the answer is the first value that is seen
a second time: a hash set and one pass.

**O(1) memory by a pigeonhole argument.** Half of the positions hold the repeated value. If no two copies
were adjacent or at distance 2, the copies would have to be at least 3 apart, which fits `n` copies into `2n`
positions only for `n ≤ 2`; the single remaining layout is `[x, a, b, x]` (distance 3). So **some two copies
are at distance at most 3**, and it suffices to compare each element with its next three neighbours. No other
value can produce an equal pair.

**Other O(1)-memory ideas.**

- *Random probing*: pick two random positions; they hold the same value with probability about 1/4, so the
  expected number of trials is constant.
- *Boyer-Moore voting* does **not** apply directly: it needs a strict majority (more than half), and here the
  value has exactly half.

## Approaches

### 1. Return the first value seen twice (hash set)

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: first_seen_twice -->

### 2. The repeated value must occur twice within some window of four consecutive positions

**Complexity.** O(n) time, O(1) space.

**Choose it when** constant memory is requested.

<!-- code: nearby_equal_pair -->

## The general form

*Find the element with a guaranteed high frequency:*

- 961 N-Repeated Element in Size 2N Array (exactly half; the only duplicate).
- 169 Majority Element (more than half: voting).
- 229 Majority Element II (more than a third).
- 287 Find the Duplicate Number (one duplicate among 1..n: cycle detection).
- 217 Contains Duplicate, 219 Contains Duplicate II (duplicates within a distance).

## Edge cases

- `n = 1` (`[x, x]`).
- Copies at distance 3 in an array of four.
- Copies never adjacent.

## Related problems

- 169 Majority Element, 287 Find the Duplicate Number, 219 Contains Duplicate II.
