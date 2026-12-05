## The task

Each query sets `nums[i] = v` (the change stays). After it, split the array into a non-empty prefix and suffix so that (different primes in the
prefix) + (different primes in the suffix) is as large as possible. Return that number for every query.

## Background

**Each prime counts once or twice.** A prime that appears in the array counts at least once. It counts twice exactly when the split falls between
its first and last position (one copy on each side).

So the answer is (number of different primes) + (the most primes whose first-to-last range contains the same split).

**Keeping it up to date.** For each prime, keep its positions in a sorted set. Its range of "both sides" splits is from `first + 1` to `last`. A
segment tree over the split points supports "add 1 to a range" and "largest value anywhere". When a query changes a number, remove the old
prime's range, update its positions, and add the new range back (the same for the new prime).

## Approaches

### 1. A prime is counted on both sides of a split exactly when the split falls between its first and last position; so answer = number of distinct primes + the largest overlap of such ranges; keep each prime's positions in a sorted set and the overlaps in a segment tree with range add and max

**Complexity.** O((n + q) log n).

<!-- code: cover_between_first_and_last -->

## The general form

*"Best split point" with items counted on both sides: each item covers a range of split points; a segment tree with range add and max finds the
best point, even with updates.*

- 3569 Maximize Count of Distinct Primes After Split.
- 2552 Count Increasing Quadruplets.

## Edge cases

- A prime that appears once (never counts twice).
- No primes (0).

## Related problems

- 2552.
