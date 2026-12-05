## The task

A coupon is valid if it is active, its business line is one of `electronics`, `grocery`, `pharmacy`, `restaurant`, and its code is non-empty and
made only of letters, digits and `_`. Return the valid codes, sorted by business line in that order, then by code.

## Background

**Filter, then sort by (business rank, code).**

## Approaches

### 1. Keep coupons that are active, have a known business line and a non-empty code of letters, digits and underscores; sort by the fixed business order, then by code

**Complexity.** O(n log n).

<!-- code: filter_then_sort -->

## The general form

*Validate records, then sort by a custom key.*

- 3606 Coupon Code Validator.
- 937 Reorder Data in Log Files.

## Edge cases

- An empty code.
- An unknown business line.

## Related problems

- 937.
