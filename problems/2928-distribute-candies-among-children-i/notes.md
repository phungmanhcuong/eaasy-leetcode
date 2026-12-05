## The task

Count the ways to give `n` candies to 3 children so that no child gets more than `limit`.

## Background

**The numbers are tiny** (at most 50). Choose the first two amounts; the third child gets the rest. Count the choices where the
third amount is also within the limit. For the big version, see
[problem 2929](../2929-distribute-candies-among-children-ii/README.md).

## Approaches

### 1. Try every amount for the first and second child; the third gets the rest; count the splits where everyone is within the limit

**Complexity.** O(limit²).

<!-- code: two_loops -->

## The general form

*Small counting problems: loop over all but one variable.*

- 2928 Distribute Candies Among Children I.
- 2929 Distribute Candies Among Children II.

## Edge cases

- `limit` too small to give out all candies (0).

## Related problems

- 2929.
