## The task

For each query `[l, r]`, return the smallest difference between two **different** values in `nums[l..r]`, or −1 if
all values there are equal.

## Background

**Values are at most 100.** So keep, for every position, how many times each value appeared so far (a prefix count
per value). For a query, the values present in the range are those whose count increased; going through 1 … 100
in order, the smallest gap between neighbouring present values is the answer.

## Approaches

### 1. Values are at most 100: keep, for every position, how many times each value appeared so far; a query lists the values present in its range in order and takes the smallest gap

**Complexity.** O(100 · (n + q)) time and O(100 · n) space.

<!-- code: value_prefix_counts -->

## The general form

*Range questions with a small value range: prefix counts per value.*

- 1906 Minimum Absolute Difference Queries.
- 1310 XOR Queries of a Subarray.

## Edge cases

- All values equal in a range (−1).

## Related problems

- 1310.
