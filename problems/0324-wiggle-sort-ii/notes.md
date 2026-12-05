## The task

Rearrange an array in place so that `nums[0] < nums[1] > nums[2] < nums[3] …` with **strict** inequalities. The
input is guaranteed to have such an arrangement. The follow-up asks for O(n) time and O(1) extra space.

## Background

**Peaks and valleys.** Odd positions are peaks, even positions are valleys. Every peak must be larger than both
neighbours, so the natural plan is: put the **larger half** of the values on the peaks and the **smaller half**
on the valleys. With `n` elements there are ⌈n/2⌉ valleys and ⌊n/2⌋ peaks.

**The difficulty is equal values.** Values equal to the median may land in both halves, and two of them must
never be neighbours. Writing the halves in increasing order fails:

```text
sorted: 4 5 5 6        smaller half 4 5, larger half 5 6        interleaved upwards: 4 5 5 6   ✗ (5, 5 adjacent)
```

**The cure: write both halves from the top down.** Then the copies of the median in the smaller half go to the
**first** valleys and the copies in the larger half go to the **last** peaks: as far apart as possible.

```text
smaller half downwards: 5 4       larger half downwards: 6 5        →   5 6 4 5   ✓
```

If a valid arrangement exists at all (no value occupies more than half of the positions, roughly), this
placement keeps equal values apart.

**The same idea without sorting.** "Deal out the values from the largest downwards: first to positions 1, 3,
5, …, then to positions 0, 2, 4, …" produces exactly the same arrangement. With values limited to 0 … 5000 a
**counting array** gives the descending order in O(n + V), without comparison sorting.

**The follow-up.** O(n) time and O(1) space is possible and intricate: find the median with quickselect
(problem 215), then do a three-way partition (problem 75) through a *virtual index mapping*
`i → (2i + 1) mod (n | 1)` that visits the odd positions first and then the even ones, so that "larger than the
median" elements land on peaks and "smaller" ones on valleys. It is worth knowing that it exists and what its
parts are; the two approaches here are the ones to write.

Problem 280 (Wiggle Sort, non-strict `≤ ≥`) is much easier: one pass swapping neighbours that are in the wrong
order suffices, because equal neighbours are allowed.

## Approaches

### 1. Sort, then write the smaller half and the larger half interleaved, each from its top down

**Complexity.** O(n log n) time, O(n) space for the sorted copy.

**Choose it when** asked this question.

<!-- code: sort_interleave -->

### 2. Count the values, then deal them out from the largest: odd positions first, then even

**Complexity.** O(n + V) time and O(V) space for values in `0 … V`.

**Choose it when** the value range is small, as it is here.

<!-- code: counting -->

## The general form

*Arrange values so that neighbours satisfy a relation:* decide which positions take the large values, and keep
equal values apart by filling from the extremes.

- 324 Wiggle Sort II (strict), 280 Wiggle Sort (non-strict: one greedy pass).
- 767 Reorganize String, 1054 Distant Barcodes: no two equal neighbours: place the most frequent value first on
  the even positions, then continue on the odd ones.
- 1968 Array With Elements Not Equal to Average of Neighbors: the same interleaving of halves.
- 621 Task Scheduler: the counting argument behind "the most frequent value limits everything".

## Edge cases

- One or two elements.
- Several copies of the median (the reason for writing the halves downwards).
- Odd length (the smaller half gets the extra element).

## Related problems

- 280 Wiggle Sort, 215 Kth Largest Element in an Array, 75 Sort Colors, 767 Reorganize String.
