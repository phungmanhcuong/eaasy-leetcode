## The task

For each query `(n, k)`, count the arrays of `n` positive integers whose product is exactly `k`, modulo
10⁹ + 7.

## Background

**Think in prime factors.** Write `k = p₁^e₁ · p₂^e₂ · …`. An array works when, for each prime `p`, its copies
(`e` of them) are spread over the `n` positions in any way. Different primes are independent, so multiply.

**Spreading `e` identical items over `n` positions** is "stars and bars": `C(e + n − 1, n − 1)` ways.

**Example.** `n = 2, k = 6 = 2 · 3`: each prime goes to one of 2 places: `2 · 2 = 4` arrays
(`[1,6], [6,1], [2,3], [3,2]`).

**Computing binomials modulo a prime.** Precompute factorials and their inverses (Java), or use exact big
integers (Python). Exponents are tiny (`k ≤ 10⁴` means `e ≤ 13`).

**Related:** 1641 (stars and bars), 1621.

## Approaches

### 1. Factor k; each prime's exponent e must be split among n positions: C(e + n - 1, n - 1) ways; multiply over the primes

**Complexity.** O(q · √k) plus the factorial table.

<!-- code: factor_and_choose -->

## The general form

*Count ways to reach a product: split each prime's exponent independently (stars and bars), multiply.*

- 1735 Count Ways to Make Array With Product.
- 1641 Count Sorted Vowel Strings.
- 1621 Number of Sets of K Non-Overlapping Line Segments.

## Edge cases

- `k = 1` (only the all-ones array).
- `n = 1` (only `[k]`).

## Related problems

- 1641, 1621.
