## The task

Count the integers in `[0, n]` whose binary representation contains **no two consecutive 1 bits**
(n up to 10⁹).

## Background

**How many bit strings of length `k` have no two adjacent ones?** A valid string ends in `0` (preceded by any
valid string of length `k − 1`) or in `01` (preceded by any valid string of length `k − 2`):

```text
f(k) = f(k−1) + f(k−2),      f(0) = 1,  f(1) = 2            →  1, 2, 3, 5, 8, 13, …  (Fibonacci numbers)
```

**Counting up to a bound: walk the bits of `n` from the top** (digit DP in base 2). Imagine building a number
`x ≤ n` bit by bit, staying equal to `n`'s prefix as long as possible. At each position where **`n` has a 1**:

- choosing **0** there makes `x` strictly smaller than `n`, and the remaining `bit` lower positions are then
  completely free: `f(bit)` valid completions (a 0 was just placed, so any valid string may follow);
- choosing **1** keeps `x` equal to `n`'s prefix: continue to the next bit.

At positions where `n` has a 0 the only choice that does not exceed `n` is 0.

**Stopping rule.** If `n` has two consecutive 1 bits, then after adding the count for the second of them the
"equal to n's prefix" branch itself becomes invalid: stop. If the walk reaches the end, `n` itself is valid:
add 1.

```text
n = 10 = 1010₂:   bit 3 is 1 → + f(3) = 5      (numbers 0xxx)
                  bit 1 is 1 → + f(1) = 2      (numbers 100x)
                  end reached → + 1            (1010 itself)            total 8
```

**The general technique: digit DP with a "tight" flag.** Process the digits of the bound from the most
significant; whenever a smaller digit is chosen the rest is unconstrained and can be counted by a precomputed
table; the tight path continues along the bound's own digits. Here the table is the Fibonacci sequence and the
extra state is "was the previous bit a 1".

**Brute force by construction** (append a 0 always, a 1 only after a 0) visits exactly the valid numbers:
2.2 million for the largest input. It is proportional to the answer, not to `n`, and serves as the reference.

## Approaches

### 1. Walk the bits of n from the top; at each 1 bit add the count of valid suffixes (Fibonacci)

**Complexity.** O(log n).

**Choose it when** asked this question.

<!-- code: bits_with_fibonacci -->

### 2. Generate every valid number up to n by appending bits

**Complexity.** Proportional to the answer (marked slow); the reference for the tests.

<!-- code: generate_valid_numbers -->

## The general form

See the digit-counting table in [problem 357](../0357-count-numbers-with-unique-digits/README.md). *Count
numbers ≤ N with a digit property: walk N's digits with a tight flag and a small state.*

| Problem | Base | State besides "tight" |
|---|---|---|
| 600 Non-negative Integers without Consecutive Ones | 2 | previous bit |
| 233 Number of Digit One | 10 | (counted by position) |
| 902 Numbers At Most N Given Digit Set | 10 | none |
| 1012 Numbers With Repeated Digits, 2376 | 10 | set of used digits |
| 2719 Count of Integers | 10 | digit sum so far |
| 1067 Digit Count in Range | 10 | count of the digit |

## Edge cases

- `n` itself valid (it is counted) or containing `11` (the walk stops early).
- Powers of two and numbers of the form 2ᵏ − 1.
- Small `n` (0 is always counted).

## Related problems

- 233 Number of Digit One, 902 Numbers At Most N Given Digit Set, 509 Fibonacci Number, 1012.
