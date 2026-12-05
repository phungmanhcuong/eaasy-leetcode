## The task

A notepad holds one character `A`. Two operations exist: **Copy All** (copy everything on the screen) and
**Paste** (append the last copied text). Return the minimum number of operations to have exactly `n` characters.

## Background

**The shape of every sequence of operations.** Operations come in blocks: one Copy All followed by one or more
Pastes. A block "copy, then paste `k − 1` times" **multiplies** the current length by `k` and costs `k`
operations. So a strategy is a factorisation

```text
n = k₁ · k₂ · … · k_m        with cost   k₁ + k₂ + … + k_m
```

and the task is to factor `n` so that the **sum of the factors** is as small as possible.

**Prime factors are optimal.** Splitting a composite factor `k = a·b` (with `a, b ≥ 2`) into two blocks changes
the cost from `a·b` to `a + b`, and `a + b ≤ a·b` always holds for `a, b ≥ 2`. So factors should be split as far
as possible: all the way to primes.

```text
minimum operations = sum of the prime factors of n (with multiplicity)
```

`n = 12 = 2 · 2 · 3` → 7 operations. `n = 1` needs none; a prime `n` needs `n` (one copy and `n − 1` pastes).

**Trial division** up to `√n` extracts the prime factors; whatever remains above 1 at the end is one last prime.

**The DP that leads there.** `steps[i]` = fewest operations for `i` characters. The last block multiplied some
divisor `d` of `i` by `i / d`:

```text
steps[i] = min over divisors d < i of   steps[d] + i / d
```

Computing a few values (2, 3, 4, 5, 6 → 2, 3, 4, 5, 5) reveals the pattern. *Compute small cases with the
obvious DP, spot the structure, prove it*: the same route as problems 343 (integer break) and 292.

## Approaches

### 1. The answer is the sum of the prime factors of n

**Complexity.** O(√n) time, O(1) space.

**Choose it when** you can explain why prime factors are optimal.

<!-- code: sum_of_prime_factors -->

### 2. DP: steps(i) = min over divisors d of steps(d) + i / d

**Complexity.** O(n·√n) time, O(n) space; n ≤ 1000.

**Choose it when** asked this question without the insight.

<!-- code: dp_over_divisors -->

## The general form

*Minimise a cost that depends on how a number is factored or split:*

- 650 2 Keys Keyboard (sum of factors: split into primes).
- 343 Integer Break (product of parts of a sum: use threes).
- 651 4 Keys Keyboard (a similar copy-paste DP with a different block cost).
- 2507 Smallest Value After Replacing With Sum of Prime Factors (iterate the same sum).
- 991 Broken Calculator, 397 Integer Replacement (reach a number with multiplicative steps).

## Edge cases

- n = 1 (0 operations).
- A prime n (n operations).
- Powers of a prime (2ᵏ costs 2k).

## Related problems

- 651 4 Keys Keyboard, 343 Integer Break, 2507, 991 Broken Calculator.
