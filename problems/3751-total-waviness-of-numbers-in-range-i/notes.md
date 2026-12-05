## The task

A number's *waviness* is how many of its digits (not the first or last) are strictly bigger than both neighbours or strictly smaller than both. Return
the total waviness of all numbers from `num1` to `num2`.

## Background

**Small range.** At most 10⁵ numbers, so check each one. For huge ranges, see
[problem 3753](../3753-total-waviness-of-numbers-in-range-ii/README.md).

## Approaches

### 1. The range is small: for every number, count digits that are strictly bigger or strictly smaller than both neighbours

**Complexity.** O((num2 − num1) · digits).

<!-- code: check_every_number -->

## The general form

*Small ranges: check every number.*

- 3751 Total Waviness of Numbers in Range I.
- 3753 Total Waviness of Numbers in Range II.

## Edge cases

- Numbers with fewer than 3 digits (0).

## Related problems

- 3753.
