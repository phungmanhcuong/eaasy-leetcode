## The task

The numbers are all different. Return any number that is neither the smallest nor the largest, or −1.

## Background

**Three numbers are enough.** The middle of any three different numbers has one smaller and one bigger next to it, so it is
neither the overall minimum nor the overall maximum. With fewer than three numbers, there is no such number.

**Checking.** Any valid number is accepted.

## Approaches

### 1. Numbers are different, so among any three numbers the middle one is neither the minimum nor the maximum of the whole array; with fewer than three there is none

**Complexity.** O(1).

<!-- code: middle_of_three -->

## The general form

*"Neither the min nor the max": the middle of any three distinct values.*

- 2733 Neither Minimum nor Maximum.
- 2148 Count Elements With Strictly Smaller and Greater Elements.

## Edge cases

- Fewer than three numbers (−1).

## Related problems

- 2148.
