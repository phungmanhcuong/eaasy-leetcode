## The task

You may swap two characters of a binary string (at most once). Then return the length of the longest substring with as many `0`s as `1`s.

## Background

**Prefix balance.** Count +1 for each `1` and −1 for each `0`. A substring is balanced when the prefix values at its two ends are equal. The longest
one ending at `r` starts at the earliest equal prefix value.

**What one swap can fix.** A swap that stays inside the substring changes nothing, so the useful swap trades one character inside for one outside.
That fixes a substring whose balance is off by exactly 2:

- **Two more `1`s:** swap one of them for a `0` outside. A `0` must be left outside, so the substring holds fewer than all the zeros. That means its
  length is at most `2 · zeros`.
- **Two more `0`s:** the same with ones; the length is at most `2 · ones`.

**Finding the start.** Keep, for each prefix value, the sorted list of positions where it occurs. For each end `r`, binary-search the earliest start
with the needed value that keeps the length within the cap.

## Approaches

### 1. Count +1 for a '1' and -1 for a '0'; a balanced substring has equal prefix values at its ends; one swap with a character outside fixes a substring whose balance is +2 (if a '0' is left outside) or -2 (if a '1' is left outside), which caps its length; for each end, binary-search the earliest start with the needed prefix value within that cap

**Complexity.** O(n log n).

<!-- code: prefix_balance -->

## The general form

*Longest balanced substring: equal prefix values at both ends; a one-off fix shifts the needed value by a small amount.*

- 3900 Longest Balanced Substring After One Swap.
- 525 Contiguous Array.

## Edge cases

- Only one kind of character (0).

## Related problems

- 525.
