## The task

Same as [problem 2928](../2928-distribute-candies-among-children-i/README.md), but with `n` and `limit` up to 10⁶: count the ways
to give `n` candies to 3 children with no child above `limit`.

## Background

**Without a limit.** Splitting `m` candies among 3 children can be done in `C(m + 2, 2)` ways ("stars and bars").

**Remove the bad ways.** A child with too many has at least `limit + 1`. Give that child `limit + 1` first, then split the rest
freely. Inclusion-exclusion fixes the double counting:

```text
answer = ways(n) - 3·ways(n - (L+1)) + 3·ways(n - 2(L+1)) - ways(n - 3(L+1))
```

where `ways(m) = C(m + 2, 2)`, and 0 when `m` is negative.

## Approaches

### 1. Without a limit there are C(n + 2, 2) ways; subtract the ways where some child gets more than limit, add back the ways where two do, and subtract those where all three do

**Complexity.** O(1).

<!-- code: inclusion_exclusion -->

## The general form

*Counting with upper limits: stars and bars plus inclusion-exclusion.*

- 2929 Distribute Candies Among Children II.
- 2928 Distribute Candies Among Children I.

## Edge cases

- Huge answers (above 32 bits).

## Related problems

- 2928.
