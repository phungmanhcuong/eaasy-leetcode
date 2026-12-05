## The task

Count the **distinct** subarrays that contain at most `k` numbers divisible by `p`. Two subarrays are the same if they
have the same numbers in the same order.

## Background

**At most 200 numbers,** so there are about 20,000 subarrays. The hard part is counting each distinct one once.

**A trie of subarrays.** For each start, extend the subarray one number at a time and walk down a trie keyed by numbers.
Every time a new trie node is created, a never-seen subarray has appeared. Stop extending once there are too many
divisible numbers.

(Putting every subarray as a tuple into a set also works, but costs O(n³) time and memory.)

## Approaches

### 1. For each start, extend the subarray while it has at most k numbers divisible by p; walk a trie keyed by the numbers at the same time; each new trie node is a new distinct subarray

**Complexity.** O(n²).

<!-- code: trie_of_subarrays -->

## The general form

*Count distinct substrings or subarrays: a trie built from every start.*

- 2261 K Divisible Elements Subarrays.
- 1698 Number of Distinct Substrings in a String.

## Edge cases

- All numbers equal.

## Related problems

- 1698.
