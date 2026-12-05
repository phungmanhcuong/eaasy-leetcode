## The task

You may delete digits from a number (given as a string). Return the fewest deletions that make it divisible by 25. Deleting
all digits gives 0, which counts.

## Background

**Divisible by 25 means the last two digits are 00, 25, 50 or 75.** For each of these endings:

- Find its second digit as far right as possible.
- Find its first digit as far right as possible, to the left of that.
- Delete everything after the second digit and everything between the two.

Taking the rightmost positions deletes the fewest digits.

**Also possible:** keep a single `0` (delete all other digits), or delete everything.

## Approaches

### 1. A number divisible by 25 ends in 00, 25, 50 or 75 (or is 0); for each ending, find its two digits as far right as possible and delete everything after and between; also try deleting all digits except a 0

**Complexity.** O(n).

<!-- code: endings -->

## The general form

*Divisibility by 4, 25, 100…: only the last digits matter, so try each valid ending.*

- 2844 Minimum Operations to Make a Special Number.
- 1323 Maximum 69 Number.

## Edge cases

- No 0 and no valid ending (delete everything).
- A single 0 left.

## Related problems

- 1323.
