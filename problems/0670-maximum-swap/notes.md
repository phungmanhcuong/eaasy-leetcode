## The task

Swap **at most one pair** of digits of a non-negative integer to obtain the largest possible value.

## Background

**Greedy from the most significant digit.** A number is compared digit by digit from the left, so the best swap
improves the **leftmost position that can be improved**, by as much as possible:

1. find the first position `i` whose digit is smaller than some digit to its right;
2. bring the **largest** digit found to its right into position `i`;
3. if that largest digit occurs several times, take its **last** occurrence: the smaller digit that moves the
   other way should land as far right (as insignificant) as possible. `1993 → 9913`, not `9193`.

**The table of last occurrences.** There are only ten digits. Record the rightmost index of each; then for each
position (left to right) test the digits 9, 8, … down to one more than the current digit: the first one whose
last occurrence lies to the right gives the swap. At most 10 checks per position.

**Equivalent formulation: a suffix maximum.** Scan from the right keeping the index of the largest digit seen
(preferring the rightmost on ties); every position whose digit is smaller than that maximum is a candidate
swap, and the leftmost candidate wins.

**Brute force** is a fine reference: at most 8 digits, so 28 pairs.

**Common mistakes:** swapping with the first occurrence of the maximum; swapping when the digits are equal
(pointless); creating the swap at a later position when an earlier one could be improved.

## Approaches

### 1. For the first digit that has a larger digit to its right, swap with the last occurrence of the largest such digit

**Complexity.** O(d) time for `d` digits (times the constant 10).

**Choose it when** asked this question.

<!-- code: last_occurrence -->

### 2. Try every pair of positions

**Complexity.** O(d²) swaps, each evaluated in O(d).

**Choose it when** the input is tiny, or as the reference for the tests.

<!-- code: try_all_swaps -->

## The general form

*Make a number (or string) as large or small as possible with a limited edit: fix the most significant
improvable position first.*

- 670 Maximum Swap (one swap).
- 402 Remove K Digits, 321 Create Maximum Number (deletions: monotonic stack).
- 31 Next Permutation, 556 Next Greater Element III (the smallest increase: act as far right as possible).
- 1323 Maximum 69 Number (change the first 6).
- 1505 Minimum Possible Integer After at Most K Adjacent Swaps.

## Edge cases

- Digits already in non-increasing order (no swap).
- The largest digit repeated (take the last occurrence).
- Zeros (`10`, `100`: no improvement possible).
- A single digit.

## Related problems

- 31 Next Permutation, 402 Remove K Digits, 1323 Maximum 69 Number, 556.
