## The task

Count the integers in `[left, right]` whose binary representation has a **prime number of set bits**.

## Background

**The quantity to test is tiny.** Numbers up to 10⁶ fit in 20 bits, so the number of set bits is between 0 and
20, and the only primes in that range are `2, 3, 5, 7, 11, 13, 17, 19`. Primality testing reduces to a lookup
in a fixed table.

**Counting set bits (popcount).** Library calls exist (`Integer.bitCount`, `int.bit_count()` in Python 3.10+,
`bin(x).count("1")`). By hand, Kernighan's loop removes one set bit per iteration:

```text
while x != 0:   x &= x − 1;   count += 1
```

(`x & (x − 1)` clears the lowest set bit: the idiom of problems 191 and 231.)

**A bitmask as a set of small integers.** Put a 1 at bit position `p` for every prime `p`:

```text
mask = 0b10100010100010101100        (= 665772)
is p prime?   (mask >> p) & 1
```

One shift and one AND replace a hash lookup. The same device stores "which digits were used" (sudoku, 36),
"which letters occur" (318) or "which nodes were visited" (847) in a single integer.

**The range is small** (`right − left ≤ 10⁴`), so simple enumeration is intended. For huge ranges one would
count numbers ≤ N with exactly `p` set bits combinatorially (binomial coefficients along the bits of N) and
sum over the primes `p`.

## Approaches

### 1. Count the set bits of each number and test membership in the small set of primes

**Complexity.** O(right − left) with a constant-time popcount.

**Choose it when** asked this question.

<!-- code: popcount_in_prime_set -->

### 2. The same with the primes packed into one integer used as a lookup table

**Complexity.** The same.

**Choose it when** showing the bitmask-as-set idiom.

<!-- code: prime_bitmask -->

## The general form

*Classify numbers by their popcount:*

- 762 Prime Number of Set Bits in Binary Representation.
- 191 Number of 1 Bits, 338 Counting Bits (popcount itself; DP `bits[x] = bits[x >> 1] + (x & 1)`).
- 1356 Sort Integers by The Number of 1 Bits.
- 401 Binary Watch (popcount of hours and minutes).
- 2859 Sum of Values at Indices With K Set Bits.

## Edge cases

- 1 set bit (powers of two): 1 is not prime.
- Numbers with 4, 6, 8 … set bits (composite counts).
- A range of a single number.

## Related problems

- 191 Number of 1 Bits, 338 Counting Bits, 1356, 204 Count Primes.
