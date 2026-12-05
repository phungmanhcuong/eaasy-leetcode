## The task

Choose two different positions `i` and `j`. Return the largest value of `(nums[i] − 1) · (nums[j] − 1)`.

## Background

**All numbers are at least 1**, so both factors are at least 0, and the product is biggest when both numbers
are biggest. Find the two largest numbers in one pass.

## Approaches

### 1. Find the two largest numbers in one pass; the answer is (largest - 1) * (second largest - 1)

**Complexity.** O(n) time, O(1) space.

<!-- code: top_two -->

## The general form

*Best pair: often just the top two (or bottom two) values.*

- 1464 Maximum Product of Two Elements in an Array.
- 628 Maximum Product of Three Numbers.

## Edge cases

- The largest value appears twice.
- Two elements.

## Related problems

- 628.
