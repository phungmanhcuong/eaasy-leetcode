## The task

An array holds `n` distinct numbers taken from `0, 1, …, n`. Exactly one number of that range is missing. Find
it. The follow-up asks for O(n) time and O(1) extra memory.

## Background

Compare **what should be there** (0 … n) with **what is there**. Any operation in which matching items cancel
does the comparison without extra memory. Three such operations:

**XOR.** `x ^ x = 0`, so XOR-ing all the values together with all the numbers 0 … n cancels everything that is
present and leaves the missing number (the idea of problem 136, where the "second copy" of each value is
supplied by the index range). No overflow is possible.

**Sum.** `0 + 1 + … + n = n(n + 1)/2` (Gauss). Subtract the actual sum; the difference is the missing number.
Two cautions: in fixed-width arithmetic the sums can overflow for large `n` (here n ≤ 10⁴, fine; a running
`res += i − nums[i]` stays small in any case), and the method relies on exactly one number being absent.

**Index as hash.** The values are (almost) the indices 0 … n − 1, so each value has a home cell: the cyclic sort
of problem 41. Move each value to its index; the index left without its value is the answer (or `n` if none).
This modifies the array, and it is the version that extends to "several numbers are missing" or "some are
duplicated" (448, 442, 645).

All three are O(n) time and O(1) memory. Sorting (O(n log n)) or a boolean table (O(n) memory) are the baseline
solutions.

## Approaches

### 1. XOR of all indices and all values

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question; no overflow, no modification.

<!-- code: xor -->

### 2. Expected sum minus actual sum

**Complexity.** O(n) time, O(1) space.

**Choose it when** you want the simplest argument; mention overflow.

<!-- code: sum -->

### 3. Put each value at its own index, find the gap

**Complexity.** O(n) time (each swap puts a value in its final place), O(1) space; the input is rearranged.

**Choose it when** the question grows to several missing or repeated values.

<!-- code: cyclic_sort -->

## The general form

See the tables in problems 41 and 136. *An array of n values from a range of about n: compare with the range by
cancellation or by placement.*

- 268 Missing Number (one missing), 41 First Missing Positive (unbounded values), 448 Find All Numbers
  Disappeared in an Array (several missing).
- 287 Find the Duplicate Number, 442 Find All Duplicates in an Array, 645 Set Mismatch (one duplicated and one
  missing: sum and sum of squares, or XOR and a split as in problem 260).
- 1539 Kth Missing Positive Number (sorted input: binary search on "how many are missing before index i").

## Edge cases

- 0 is missing; `n` is missing.
- An array of one element.
- Unsorted input.

## Related problems

- 136 Single Number, 41 First Missing Positive, 448 Find All Numbers Disappeared in an Array, 287 Find the
  Duplicate Number.
