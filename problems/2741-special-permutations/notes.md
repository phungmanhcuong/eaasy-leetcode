## The task

The numbers are distinct (at most 14 of them). Count the orderings where every two neighbours divide one another (one is a
multiple of the other), modulo 10⁹ + 7.

## Background

**DP over which numbers are used and which came last.** The rule only links neighbours, so to extend an ordering we only
need to know the set of numbers used so far and the last one. `ways[mask][last]` counts orderings of the numbers in `mask`
that end with `last`. Extend with any unused number that divides or is divided by `last`.

With 14 numbers there are 2¹⁴ · 14 states, each trying 14 next numbers.

## Approaches

### 1. ways[mask][last] = orders of the numbers in mask that end with nums[last] and follow the rule; extend with any unused number that divides or is divided by the last one

**Complexity.** O(2ⁿ · n²).

<!-- code: mask_last_dp -->

## The general form

See [problem 847](../0847-shortest-path-visiting-all-nodes/README.md): orderings with neighbour rules: DP over (set used,
last item).

- 2741 Special Permutations.
- 526 Beautiful Arrangement.

## Edge cases

- No valid ordering (0).

## Related problems

- 526.
