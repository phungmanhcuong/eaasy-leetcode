## The task

A subsequence is *good* if every two neighbours in it differ by exactly 1. Add up the elements of all good subsequences (a single number
counts), modulo 10⁹ + 7.

## Background

**Track two things per ending value:** how many good subsequences end with that value, and the total of their sums.

**Adding `x`.** New subsequences ending at `x`: `x` alone, or any good subsequence ending with `x − 1` or `x + 1`, extended by `x`. Each new one
gets `x` added to its sum. So:

```text
new count = 1 + count[x-1] + count[x+1]
new sum   = sum[x-1] + sum[x+1] + (new count) * x
```

## Approaches

### 1. For each value keep how many good subsequences end with it and the total of their sums; a new x starts its own, or extends those ending in x - 1 or x + 1; the sum grows by x for each of them

**Complexity.** O(n).

<!-- code: count_and_sum -->

## The general form

*Sum of a value over all subsequences: keep (count, sum) per state; adding an item adds item × count to the sum.*

- 3351 Sum of Good Subsequences.
- 1027 Longest Arithmetic Subsequence.

## Edge cases

- One number.

## Related problems

- 1027.
