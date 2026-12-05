## The task

Split a binary array into **three non-empty contiguous parts** that represent the same binary value (leading
zeros allowed). Return `[i, j]` such that the parts are `arr[0 … i]`, `arr[i+1 … j−1]`, `arr[j … n−1]`, or
`[−1, −1]`.

## Background

**Equal values ⇒ equal numbers of ones.** Ignoring leading zeros, equal values have identical bit patterns,
so each part contains exactly `ones / 3` ones. If the total is not divisible by 3: impossible. If there are no
ones at all, every split works.

**The last part dictates the pattern.** The third part ends at the end of the array, so its significant bits
are fixed: from its first `1` (the `(2k+1)`-th one of the array, `k = ones / 3`) to the end, **including the
trailing zeros**. Leading zeros are free, trailing zeros are not: a trailing zero doubles the value.

**Compare three aligned copies.** Let `first`, `second`, `third` be the positions of the 1st, `(k+1)`-th and
`(2k+1)`-th ones: the first significant bit of each part. Advance the three pointers together while the bits
agree, until `third` reaches the end. If they disagree earlier, no split exists. Otherwise the first part ends
at `first − 1` and the third starts at `second` (the zeros between a part's end and the next part's first one
become leading zeros of the next part).

**Why no overlap check is needed.** Each part contains exactly `k` ones and the pointers stop after copying
the third part's length; if the first copy ran into the second part's ones, the patterns would have `> k`
ones and the comparison would fail.

**Pattern.** *Use a counting invariant to locate the pieces, then verify:* the same two-step structure as
1013 (three parts with equal sum), 2025, 1573 (ways to split a binary string into three parts with equal
ones).

## Approaches

### 1. Each part must hold a third of the ones; the last part fixes the pattern, the other two are compared against it

**Complexity.** O(n) time, O(1) extra space (the Python version stores the positions of the ones: O(n)).

<!-- code: count_ones -->

## The general form

*Split into k parts with an equal invariant: divide the total, locate boundaries by counting, verify.*

- 927 Three Equal Parts (equal binary value).
- 1013 Partition Array Into Three Parts With Equal Sum.
- 1573 Number of Ways to Split a String (equal ones: count the freedom in the zeros).
- 698 Partition to K Equal Sum Subsets (non-contiguous: search).
- 2147 Number of Ways to Divide a Long Corridor.

## Edge cases

- All zeros (any split).
- A number of ones not divisible by 3.
- Trailing zeros of the last part that the earlier parts cannot supply.
- Leading zeros (ignored).

## Related problems

- 1013, 1573, 67 Add Binary.
