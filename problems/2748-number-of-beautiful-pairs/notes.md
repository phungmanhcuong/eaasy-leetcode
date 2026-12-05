## The task

Count pairs `i < j` where the first digit of `nums[i]` and the last digit of `nums[j]` have no common factor above 1.

## Background

**Only digits matter.** Keep how many earlier numbers start with each digit 1 to 9. For each number, add up the counts of the
first digits that are coprime with its last digit. That is 9 checks per number.

## Approaches

### 1. Keep how many earlier numbers start with each digit 1-9; for each number, add the counts of first digits that share no factor with its last digit

**Complexity.** O(9n).

<!-- code: first_digit_counts -->

## The general form

*Pairs that depend on a small feature: count earlier items by that feature.*

- 2748 Number of Beautiful Pairs.
- 1512 Number of Good Pairs.

## Edge cases

- A last digit of 0 (only first digit 1 works).

## Related problems

- 1512.
