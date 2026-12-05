## The task

You may change up to three numbers to any value. Return the smallest possible difference between the largest
and the smallest number afterwards.

## Background

**Changing a number = removing it.** A changed number can be set to a value already in the middle, so it no
longer affects the max or min. So the question is: which 3 numbers to remove to make `max − min` smallest?

**Only the ends are worth removing.** Removing a middle number does not change the max or min. After sorting,
remove some numbers from the low end and the rest from the high end: 0 + 3, 1 + 2, 2 + 1 or 3 + 0. Try all
four.

**Four or fewer numbers:** change three of them to equal the fourth: 0.

**Related:** 2567 (the same with two changes), 1984.

## Approaches

### 1. Sort; changing 3 numbers is the same as removing 3 from the ends; try the 4 ways to split them between the low end and the high end

**Complexity.** O(n log n) (O(n) by finding only the 4 smallest and 4 largest).

<!-- code: four_options -->

## The general form

*Remove a few items to shrink a range: only the extremes matter; try every split between the two ends.*

- 1509 Minimum Difference Between Largest and Smallest Value in Three Moves.
- 2567 Minimum Score by Changing Two Elements.

## Edge cases

- Four numbers or fewer (0).
- Outliers on one side only.

## Related problems

- 2567.
