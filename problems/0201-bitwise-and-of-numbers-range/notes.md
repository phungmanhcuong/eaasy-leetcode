## The task

Return the bitwise AND of **all** integers in the range `[left, right]`.

## Background

**Do not loop over the range.** It can hold two billion numbers. The answer has a structure that makes the
numbers in between irrelevant.

**The answer is the common binary prefix of the two ends.** Write `left` and `right` in binary and find the first
(highest) bit position where they differ. Above it both share a prefix `P`. At that position `left` has 0 and
`right` has 1 (because `left < right`):

```text
left  = P 0 x x x
right = P 1 y y y
```

Counting from `left` up to `right` passes through `P 0 1 1 1` and `P 1 0 0 0`. Between these two neighbours
**every bit at or below the differing position changes**, so each of those positions holds a 0 in at least one
number of the range and vanishes in the AND. The prefix `P` is the same in every number of the range and
survives. Hence

```text
AND of [left, right] = P followed by zeros
```

**Two ways to get the common prefix.**

- Shift both numbers right until they are equal, counting the shifts; shift the result back.
- Clear the lowest set bit of `right` (`right & (right − 1)`, problem 191) while `right > left`. Each step
  removes a bit that lies below the common prefix; when `right ≤ left`, exactly the prefix is left.

The observation behind it, *an AND over a range can only keep bits that never change inside the range*, and its
twin for OR, are the basis of problems on AND/OR of subarrays: the value changes at most 32 times as a subarray
grows.

## Approaches

### 1. Shift both ends right until they are equal

**Complexity.** At most 31 shifts: O(1) for 32-bit integers.

**Choose it when** asked this question; the code states the "common prefix" idea directly.

<!-- code: common_prefix_shift -->

### 2. Clear the lowest set bit of the right end until it is not above the left end

**Complexity.** One step per bit removed, at most 31.

**Choose it when** you know the `n & (n − 1)` trick; it is the shortest form.

<!-- code: clear_lowest_bit -->

## The general form

*Bit operations over a range or a growing subarray: only a few bits can still change.*

- 201 Bitwise AND of Numbers Range (common prefix).
- 898 Bitwise ORs of Subarrays, 1521 Find a Value of a Mysterious Function Closest to Target: the set of distinct
  AND/OR values of subarrays ending at each index has at most 32 members.
- 2411 Smallest Subarrays With Maximum Bitwise OR, 2401 Longest Nice Subarray.
- 1310 XOR Queries of a Subarray: XOR has an inverse, so prefix values work; AND and OR do not.

## Edge cases

- `left == right` (the number itself).
- A range that crosses a power of two (the answer is 0 when the highest bits differ).
- `left = 0`.

## Related problems

- 191 Number of 1 Bits, 898 Bitwise ORs of Subarrays, 2419 Longest Subarray With Maximum Bitwise AND,
  231 Power of Two.
