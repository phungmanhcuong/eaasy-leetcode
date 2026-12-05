## The task

You may add 1 to any numbers (at most once each). Then pick numbers that, after sorting, are consecutive values (like 3, 4, 5). Return the
most numbers you can pick.

## Background

**Process numbers in sorted order.** Keep `longest[v]`: the longest run of consecutive values that ends with value `v`.

**Each number has two choices:**

- keep it as `x`: it extends the run ending at `x − 1`;
- raise it to `x + 1`: it extends the run ending at `x`.

Compute both from the old values first, then update `longest[x + 1]` and `longest[x]`. That way one number is never used twice.

## Approaches

### 1. Sort; longest[v] = longest run of consecutive values ending at v; each number x can be x + 1 (extend the run ending at x) or stay x (extend the run ending at x - 1); update x + 1 first so x is not used twice

**Complexity.** O(n log n).

<!-- code: run_by_value -->

## The general form

*Longest run of consecutive values with small changes allowed: DP keyed by the value, in sorted order.*

- 3041 Maximize Consecutive Elements in an Array After Modification.
- 128 Longest Consecutive Sequence.

## Edge cases

- Duplicates (one of them can move up).

## Related problems

- 128.
