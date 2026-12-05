## The task

Count the substrings that do not contain `a`, `b`, `c` in that order (not necessarily next to each other).

## Background

**Count by the end.** Fix the end `r`. A longer substring (earlier start) can only contain more, so the bad starts are all starts up to some latest
one. To push that latest start as far right as possible, use the last `c` up to `r`, then the last `b` before it, then the last `a` before that. That
`a`'s index is the latest bad start; every start after it is fine.

**Last positions.** For each letter, an array "last index up to `i`" makes each step O(1).

## Approaches

### 1. For a substring ending at r, the latest start that still contains a, b, c in order uses the last c up to r, the last b before it, and the last a before that; every start after that a gives a valid substring

**Complexity.** O(n).

<!-- code: latest_abc_start -->

## The general form

*Count substrings avoiding a subsequence: for each end, find the latest start that still contains it, greedily from the back.*

- 4104 Count Valid Substrings II.
- 4102 Count Valid Substrings I.

## Edge cases

- No `c` at all (every substring counts).

## Related problems

- 4102, 1358.
