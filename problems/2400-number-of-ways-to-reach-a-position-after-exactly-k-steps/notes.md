## The task

On an infinite number line, take exactly `k` steps, each one left or right by 1. Count the different ways to go from
`startPos` to `endPos`, modulo 10⁹ + 7.

## Background

**Only the number of right steps matters.** With `r` steps towards the end point and `k − r` away from it, you move
`r − (k − r) = 2r − k`. To cover the distance `d`, you need `r = (k + d) / 2`. That must be a whole number and `d ≤ k`;
otherwise there are no ways.

**Which steps go right?** Any `r` of the `k` steps: `C(k, r)` ways. Java builds it with one row of Pascal's triangle
(modulo 10⁹ + 7); Python has exact big numbers.

## Approaches

### 1. With r steps right and k - r left, you move r - (k - r); to end at endPos you need r = (k + d) / 2 where d is the distance; so the answer is C(k, r) if that is a whole number between 0 and k, else 0

**Complexity.** O(k²) in Java (Pascal's row), O(k) in Python.

<!-- code: choose_right_steps -->

## The general form

*Walks with ±1 steps: count the forward steps, then choose which steps they are.*

- 2400 Number of Ways to Reach a Position After Exactly k Steps.
- 62 Unique Paths.

## Edge cases

- Wrong parity (0).
- `d = k` (exactly one way).

## Related problems

- 62.
