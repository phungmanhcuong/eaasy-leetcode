## The task

For each rotation of `s`, count the neighbouring pairs of equal letters (not wrapping around the end). Return how many rotations have exactly `k`.

## Background

**Small input.** With `n ≤ 100`, build each rotation and count its pairs.

## Approaches

### 1. For each of the n rotations, count neighbouring equal letters (not wrapping around) and compare with k

**Complexity.** O(n²).

<!-- code: check_each_rotation -->

## The general form

*Rotations of a short string: try each one.*

- 4043 Count Rotations With Exactly K Equal Adjacent Pairs.
- 796 Rotate String.

## Edge cases

- All letters equal (every rotation has `n − 1`).

## Related problems

- 796.
