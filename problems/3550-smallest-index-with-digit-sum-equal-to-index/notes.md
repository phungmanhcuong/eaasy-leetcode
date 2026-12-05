## The task

Return the smallest index `i` where the digits of `nums[i]` add up to `i`, or −1.

## Background

**Check the indexes in order.** The first match is the answer.

## Approaches

### 1. Go through the indexes in order and return the first one whose number has a digit sum equal to the index

**Complexity.** O(n · digits).

<!-- code: check_each_index -->

## The general form

*"Smallest index with a property": scan from the left and stop at the first match.*

- 3550 Smallest Index With Digit Sum Equal to Index.
- 2057 Smallest Index With Equal Value.

## Edge cases

- No match (−1).

## Related problems

- 2057.
