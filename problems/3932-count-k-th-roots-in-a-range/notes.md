## The task

Count the numbers from `l` to `r` that are perfect `k`-th powers (`x^k` for a whole number `x`).

## Background

**Count up to a value.** The `k`-th powers from 0 to `v` are `0^k, 1^k, …, f^k`, where `f` is the whole `k`-th root of `v`. That is `f + 1` numbers.
The answer is `count(r) − count(l − 1)`.

**Exact roots.** A floating-point root can be off by one near exact powers. Start from the floating guess and nudge it with exact integer checks
(capping the powers so they cannot overflow).

## Approaches

### 1. The k-th powers up to v are 0^k, 1^k, ..., f^k with f = the whole k-th root of v; so count = (root of r) - (root of l - 1), with the root computed from a floating guess and fixed up with exact checks

**Complexity.** O(log r) for the fix-up loops (a few steps in practice).

<!-- code: count_by_roots -->

## The general form

*Counting perfect powers: count up to `r` minus count up to `l − 1`, with exact integer roots.*

- 3932 Count K-th Roots in a Range.
- 69 Sqrt(x).

## Edge cases

- `l = 0` (0 is a `k`-th power).
- `k = 1` (every number).

## Related problems

- 69, 367.
