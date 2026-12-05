## The task

Choose a non-empty group of students. Its strength is the product of their scores (which may be negative or zero). Return
the largest strength.

## Background

**Very few students.** With at most 13, there are at most 8,191 groups, so try them all.

(Without that limit, a greedy works: multiply all non-zero numbers, and if the number of negatives is odd, leave out the
negative closest to zero; zeros and a single negative need care.)

## Approaches

### 1. There are at most 13 numbers, so try every non-empty group and keep the largest product

**Complexity.** O(2ⁿ · n).

<!-- code: all_subsets -->

## The general form

*Few items: try every subset.*

- 2708 Maximum Strength of a Group.
- 152 Maximum Product Subarray.

## Edge cases

- One negative number alone.
- Zeros.

## Related problems

- 152.
