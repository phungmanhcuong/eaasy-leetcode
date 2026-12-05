## The task

From each rectangle you can cut a square whose side is at most the shorter side. How many rectangles can give
the largest possible square?

## Background

**Each rectangle's best square has side `min(length, width)`.** Find the largest of these and count how many
rectangles reach it.

## Approaches

### 1. Each rectangle gives a square of side min(length, width); count how many reach the largest side

**Complexity.** O(n).

<!-- code: largest_square_count -->

## The general form

*Count items that reach the maximum: track the maximum and its count together.*

- 1725 Number Of Rectangles That Can Form The Largest Square.
- 1431 Kids With the Greatest Number of Candies.

## Edge cases

- One rectangle.

## Related problems

- 1431.
