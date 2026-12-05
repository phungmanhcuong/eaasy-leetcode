## The task

An array of length `n` holds integers from 1 to `n`; each value appears **once or twice**. Return all values
that appear twice, in O(n) time and using only constant extra space.

## Background

A hash set would do it in O(n) memory. The constraint "values are in `1 … n`, the array has `n` cells" is an
invitation to **use the array itself as the hash table**: value `v` owns cell `v − 1`.

**Sign marking.** Record "value `v` has been seen" by making the number in cell `v − 1` **negative**. The sign
is a spare bit: the magnitude still holds the original value (read every cell through `abs`). When a value `v`
finds its cell already negative, it is being seen for the second time: a duplicate. One pass; a second pass
restores the signs if the input must be left intact.

**Cyclic sort.** Rearrange so that every value sits in its own cell: repeatedly swap `a[i]` to index
`a[i] − 1` until the current cell is correct **or the destination already holds the same value** (then the
value has a twin and cannot be placed). Each swap puts one value home for good, so there are at most `n` swaps
in total. Afterwards the cells where `a[i] ≠ i + 1` hold exactly the duplicates (and their indices name the
missing values: problem 448 reads off the other half).

Both treat **indices as keys**. They require permission to modify the input (even if temporarily) and values
confined to the index range. Without that permission, problem 287 shows what remains (cycle detection, binary
search on the value).

## Approaches

### 1. Mark index value - 1 by negating; a value seen twice finds its mark

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** asked this question.

<!-- code: sign_marking -->

### 2. Put every value v at index v - 1; misplaced values are the duplicates

**Complexity.** O(n) time (at most n swaps), O(1) extra space besides the working copy made here.

**Choose it when** the missing values are wanted too.

<!-- code: cyclic_sort -->

## The general form

See the tables in problems 41, 268 and 287. *Values drawn from the index range: let each value mark or occupy
its own cell.*

| Problem | Read off at the end |
|---|---|
| 442 Find All Duplicates in an Array | values seen twice |
| 448 Find All Numbers Disappeared in an Array | indices never marked |
| 41 First Missing Positive | the first cell without its value |
| 645 Set Mismatch | the duplicate and the missing value |
| 287 Find the Duplicate Number | (read-only variant: cycle detection) |

## Edge cases

- No duplicates.
- Every value duplicated.
- The value `n` (its cell is the last one).
- The same cell being read after it was negated (always read through `abs`).

## Related problems

- 448 Find All Numbers Disappeared in an Array, 41 First Missing Positive, 287 Find the Duplicate Number, 645 Set
  Mismatch.
