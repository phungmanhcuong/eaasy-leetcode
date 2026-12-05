## The task

Using each given digit at most once, how many different 3-digit even numbers (no leading zero) can you make?

## Background

**Few digits.** There are at most 10 digits, so try every ordered pick of 3 positions and keep the valid numbers in a set (a set removes repeats
made from equal digits).

## Approaches

### 1. Try every ordered pick of 3 different positions; keep the numbers with no leading zero and an even last digit in a set, and return its size

**Complexity.** O(n³).

<!-- code: all_three_digit_picks -->

## The general form

*Count different numbers built from given digits: try all picks and use a set.*

- 3483 Unique 3-Digit Even Numbers.
- 2094 Finding 3-Digit Even Numbers.

## Edge cases

- Repeated digits.
- A 0 that cannot go first.

## Related problems

- 2094.
