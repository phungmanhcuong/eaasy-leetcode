## The task

Half of the numbers are even and half are odd. Rearrange the array so that **even indices hold even values
and odd indices hold odd values**. Any valid arrangement is accepted.

## Background

**Misplaced elements come in pairs.** Because the counts are balanced, the number of odd values sitting at
even indices equals the number of even values sitting at odd indices. Swapping one of each kind fixes both.

**In place with two pointers of different stride.** `even` walks the even indices, `odd` walks the odd ones.
Whenever `a[even]` is odd, advance `odd` (by 2) to the next odd index holding an even value and swap. Each
pointer only moves forward: O(n) time, O(1) space. The inner loop cannot run off the array because a partner
is guaranteed to exist.

**Out of place with two write positions.** Route each value to the next free index of its parity: one pass,
O(n) extra memory, and each parity class keeps its original order (stable).

**Checking.** Many outputs are valid; the tests verify that the result is a permutation of the input with
`value % 2 == index % 2` everywhere.

**Compare with 905** (all evens first): the same partition idea, with the "sides" interleaved instead of
contiguous. Interleaving by writing with stride 2 also solves 324 (wiggle sort II) and 2149 (rearrange by
sign).

## Approaches

### 1. In place: for every even index holding an odd value, find the next odd index holding an even value and swap

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** in-place is requested (the follow-up).

<!-- code: swap_misplaced -->

### 2. New array with one write position for even values and one for odd values

**Complexity.** O(n) time and space.

**Choose it when** simplicity or stability matters.

<!-- code: two_write_pointers -->

## The general form

*Distribute two classes of elements over interleaved positions:*

- 922 Sort Array By Parity II (by value parity).
- 2149 Rearrange Array Elements by Sign.
- 905 Sort Array By Parity (contiguous groups).
- 324 Wiggle Sort II (small and large halves interleaved).
- 2164 Sort Even and Odd Indices Independently.

## Edge cases

- Already valid.
- Every element misplaced.
- Two elements.
- Duplicated values.

## Related problems

- 905 Sort Array By Parity, 2149, 324 Wiggle Sort II.
