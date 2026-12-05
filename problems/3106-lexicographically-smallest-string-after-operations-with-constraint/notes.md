## The task

The distance between two letters is measured around the alphabet circle (`a` and `z` are 1 apart). Change letters of `s` so that the total
distance from the original is at most `k`, and return the alphabetically smallest result.

## Background

**Earlier letters matter most.** Walk from the left:

- If turning this letter into `a` costs at most what is left (going down, or wrapping up past `z`), do it.
- Otherwise lower it by everything that is left and stop.

## Approaches

### 1. Earlier letters matter most; walk from the left: if the budget can turn this letter into 'a' (going either way around the alphabet), do it; otherwise lower it as far as the budget allows and stop

**Complexity.** O(n).

<!-- code: lower_from_left -->

## The general form

*Smallest string with a change budget: spend the budget from the left.*

- 3106 Lexicographically Smallest String After Operations With Constraint.
- 1663 Smallest String With A Given Numeric Value.

## Edge cases

- `k = 0` (unchanged).

## Related problems

- 1663.
