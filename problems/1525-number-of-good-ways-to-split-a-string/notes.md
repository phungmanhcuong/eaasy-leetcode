## The task

Split the string into two non-empty parts. A split is *good* if both parts contain the same number of
different letters. Count the good splits.

## Background

**Move the split from left to right.** Keep the different letters on the left (a set) and the letter counts
on the right (a counter; a letter leaves the right side when its count hits 0). Each step moves one letter
across, then compare the two numbers.

(Or precompute "distinct letters in each suffix" in one backwards pass, as in the Java version.)

## Approaches

### 1. Count distinct letters in every prefix and every suffix; a split is good when the two counts match

**Complexity.** O(n).

<!-- code: left_right_distinct -->

## The general form

*Best or counted split points: maintain the summary of both sides as the split moves.*

- 1525 Number of Good Ways to Split a String.
- 1422 Maximum Score After Splitting a String.

## Edge cases

- One letter (no split possible).
- All the same letter.

## Related problems

- 1422.
