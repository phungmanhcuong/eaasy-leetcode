## The task

The Tribonacci sequence is `T(0) = 0, T(1) = 1, T(2) = 1` and `T(n+3) = T(n) + T(n+1) + T(n+2)`. Return
`T(n)` for `n ≤ 37`.

## Background

**A linear recurrence of order 3.** Each term depends on the previous three: keep exactly those three and
slide them forward. O(n) time, O(1) space.

**Do not recurse naively.** The direct recursion branches three ways per call and takes exponential time
(`T(37)` would need billions of calls); memoisation or iteration is required.

**Indexing the loop.** Two equivalent styles: start with `(T(0), T(1), T(2))` and shift `n` times, returning
the first component; or handle `n < 3` separately and loop from 3.

**Size.** `T(37) = 2,082,876,103` still fits in a signed 32-bit integer (the reason for the limit 37).

**For huge `n`: matrix power.** Any linear recurrence is a matrix multiplication,

```text
[T(n+1), T(n+2), T(n+3)]ᵀ = M · [T(n), T(n+1), T(n+2)]ᵀ       M = [[0,1,0],[0,0,1],[1,1,1]]
```

so `T(n)` comes from `Mⁿ` in O(log n) multiplications (see 509, 70, 1220, 935).

## Approaches

### 1. Iterate the recurrence keeping only the last three values

**Complexity.** O(n) time, O(1) space.

<!-- code: rolling_three -->

## The general form

*Fixed-order linear recurrences: rolling variables, or matrix exponentiation for large n.*

- 1137 N-th Tribonacci Number.
- 509 Fibonacci Number, 70 Climbing Stairs.
- 746 Min Cost Climbing Stairs, 198 House Robber (the same rolling scheme with min / max).
- 1220 Count Vowels Permutation, 935 Knight Dialer (vector recurrences).

## Edge cases

- `n = 0, 1, 2` (the base values).
- `n = 37` (the largest value within 32 bits).

## Related problems

- 509 Fibonacci Number, 70 Climbing Stairs, 746.
