## The task

An array holds only the values 0, 1 and 2 (red, white, blue). Sort it in place without a library sort. The
follow-up asks for one pass and constant extra memory.

## Background

**Sorting with few distinct keys is not comparison sorting.** A general sort needs O(n log n) comparisons. With
three possible values, the O(n log n) bound does not apply: the data can be sorted in O(n) by **counting** (how
many of each?) or by **partitioning** (move each value to its region).

**Three-way partition (Dijkstra's "Dutch national flag").** Keep three pointers that divide the array into four
regions:

```text
[ 0 0 0 | 1 1 1 | ? ? ? ? | 2 2 2 ]
        low     mid      high
```

Look at `nums[mid]`, the first unknown value:

- **1:** it is in the right place: `mid++`.
- **0:** swap it with `nums[low]` (the first 1), then `low++` and `mid++`.
- **2:** swap it with `nums[high]` (the last unknown), then `high--`, and **do not advance `mid`**.

The asymmetry is the point of the algorithm. After a swap with `low`, the value arriving at `mid` came from the
region of 1s (or is the same element), so it is known. After a swap with `high`, the arriving value came from the
unknown region and must be examined.

**Why it matters beyond colours.** This is the partition step of **three-way quicksort**: `< pivot`, `= pivot`,
`> pivot`. It makes quicksort linear on inputs with many equal keys, where the two-way partition degrades.

## Approaches

### 1. One pass, three regions (Dutch national flag)

**Complexity.** Each step shrinks the unknown region by one: O(n) time, O(1) space, one pass.

**Choose it when** the follow-up is asked, or the elements are records sorted by a three-valued key (they must
be moved, they cannot be "recreated" from counts).

<!-- code: dutch_flag -->

### 2. Count, then overwrite

Count the 0s, 1s and 2s; rewrite the array.

**Complexity.** O(n) time in two passes, O(1) space (three counters).

**Choose it when** the elements are bare numbers and two passes are acceptable. This is *counting sort*, which
extends to any small key range `k` in O(n + k).

<!-- code: counting -->

## The general form

*Rearrange an array in place into a few regions defined by a test:*

| Problem | Regions |
|---|---|
| 75 Sort Colors | 0 / 1 / 2 |
| 215 Kth Largest (quickselect), quicksort | `< pivot` / `= pivot` / `> pivot` |
| 905 Sort Array By Parity, 283 Move Zeroes | two regions |
| 324 Wiggle Sort II | three-way partition around the median, with index mapping |
| 86 Partition List | the same on a linked list, by building two lists |

## Edge cases

- One element; all elements equal.
- A colour that does not occur.
- A 2 swapped into `mid` from the end (the reason `mid` stays).

## Related problems

- 215 Kth Largest Element in an Array, 283 Move Zeroes, 905 Sort Array By Parity, 912 Sort an Array.
