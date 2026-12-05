## The task

Among all subarrays with the largest possible bitwise AND, return the length of the longest one.

## Background

**AND can only lose bits.** The AND of a group is never bigger than its smallest member. So the largest possible AND is the
largest number itself, and a subarray reaches it only if every number in it equals that largest number.

**So:** find the longest run of the largest number.

## Approaches

### 1. AND never gets bigger than its smallest part, so the best AND is the largest number; the answer is the longest run of that number

**Complexity.** O(n).

<!-- code: run_of_max -->

## The general form

*AND only removes bits: a bigger group can never have a bigger AND.*

- 2419 Longest Subarray With Maximum Bitwise AND.
- 2275 Largest Combination With Bitwise AND Greater Than Zero.

## Edge cases

- The largest number appears in several runs.

## Related problems

- 2275.
