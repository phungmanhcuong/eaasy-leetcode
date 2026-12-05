## The task

Same as [problem 3264](../3264-final-array-state-after-k-multiplication-operations-i/README.md), but `k` can be 10⁹ and numbers get huge:
return the final values modulo 10⁹ + 7.

## Background

**Phase 1: simulate for a while.** Keep multiplying the smallest number until even the smallest one, multiplied once more, would pass the
largest. Each number is multiplied at most about 30 times before that happens.

**Phase 2: it goes round.** From then on, multiplying the smallest number makes it the largest, so the operations visit the numbers in a fixed
order, round and round. With `k` left: everyone gets `k / n` more multiplications, and the first `k % n` (smallest first) get one extra. Fast
power modulo 10⁹ + 7 does the rest.

**Multiplier 1** never changes anything.

## Approaches

### 1. Simulate with a heap only until every number is within one multiplication of the largest; from then on the operations go round the numbers in a fixed order, so each gets k / n more, the first k % n get one extra, done with fast powers mod 10^9 + 7

**Complexity.** O(n log n log(max) + n log k).

<!-- code: heap_then_rounds -->

## The general form

*Huge repetition counts: simulate until the pattern becomes regular, then jump with arithmetic.*

- 3266 Final Array State After K Multiplication Operations II.
- 3264 Final Array State After K Multiplication Operations I.

## Edge cases

- `multiplier = 1`.

## Related problems

- 3264.
