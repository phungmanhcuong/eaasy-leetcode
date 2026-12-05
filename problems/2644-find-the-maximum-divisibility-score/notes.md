## The task

The score of a divisor is how many numbers it divides. Return the divisor with the highest score (the smallest one on ties).

## Background

**Score every divisor** and compare by (score, then smaller value).

## Approaches

### 1. For each divisor, count the numbers it divides; keep the highest count, the smallest divisor on ties

**Complexity.** O(n · d).

<!-- code: score_each -->

## The general form

*Best item by a score with a tie-break: compare by a pair of keys.*

- 2644 Find the Maximum Divisibility Score.
- 2453 Destroy Sequential Targets.

## Edge cases

- No divisor divides anything (the smallest divisor).

## Related problems

- 2453.
