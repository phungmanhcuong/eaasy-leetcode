## The task

Balls numbered `lowLimit … highLimit` go into the box numbered by the sum of the ball's digits. Return how many
balls the fullest box gets.

## Background

**Count per digit sum.** Compute each ball's digit sum and count. (See also
[problem 1399](../1399-count-largest-group/README.md).)

## Approaches

### 1. Count how many balls fall into each digit-sum box and return the largest count

**Complexity.** O(n · digits).

<!-- code: digit_sum_counts -->

## The general form

*Group by a computed key, then look at the group sizes.*

- 1742 Maximum Number of Balls in a Box.
- 1399 Count Largest Group.

## Edge cases

- One ball.

## Related problems

- 1399.
