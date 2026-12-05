## The task

For each kid: if they got all the extra candies, would they have the most candies (ties allowed)?

## Background

**Compare with the current maximum.** The other kids keep their candies, so kid `i` would have the most
exactly when `candies[i] + extra ≥ max(candies)`.

## Approaches

### 1. Find the current maximum; a kid can reach it if their candies plus the extra are at least that maximum

**Complexity.** O(n).

<!-- code: compare_to_max -->

## The general form

*Questions about "the largest": compute it once, then compare.*

- 1431 Kids With the Greatest Number of Candies.
- 747 Largest Number At Least Twice of Others.

## Edge cases

- Ties with the maximum (true).

## Related problems

- 747.
