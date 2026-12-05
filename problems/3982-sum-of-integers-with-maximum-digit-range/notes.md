## The task

A number's digit range is its largest digit minus its smallest digit. Add up the numbers whose digit range equals the largest digit range in the
array.

## Background

**One pass.** Compute each range; when a bigger range appears, restart the sum.

## Approaches

### 1. Compute each number's largest digit minus smallest digit, find the largest such range, and add the numbers that have it

**Complexity.** O(n · number of digits).

<!-- code: range_per_number -->

## The general form

*Sum of the items with the best score: track the best score and its sum together.*

- 3982 Sum of Integers With Maximum Digit Range.
- 2535 Difference Between Element Sum and Digit Sum of an Array.

## Edge cases

- Zeros inside numbers (they count as digit 0).

## Related problems

- 3945.
