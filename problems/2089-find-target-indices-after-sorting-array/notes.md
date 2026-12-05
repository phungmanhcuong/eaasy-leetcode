## The task

Sort the array; return the indexes where `target` ends up (in increasing order).

## Background

**No sort needed.** After sorting, the target's copies sit right after all smaller numbers. So count the smaller
numbers and the copies of the target.

## Approaches

### 1. After sorting, the target takes the places right after all smaller numbers; count the smaller ones and the equal ones

**Complexity.** O(n).

<!-- code: count_smaller -->

## The general form

*A value's place after sorting = how many values are smaller.*

- 2089 Find Target Indices After Sorting Array.
- 1365 How Many Numbers Are Smaller Than the Current Number.

## Edge cases

- Target missing (empty list).

## Related problems

- 1365.
