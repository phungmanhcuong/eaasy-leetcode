## The task

Split a deck into groups that all have the **same size `x > 1`**, each group consisting of cards with the same
value. Decide whether this is possible.

## Background

**Reduce to the counts.** Cards of one value can only be grouped with each other. If value `v` occurs
`count[v]` times, it forms `count[v] / x` groups, which requires `x` to divide `count[v]`. So:

```text
possible  ⇔  some x ≥ 2 divides every count  ⇔  gcd of all counts ≥ 2
```

The second equivalence: the common divisors of a set of numbers are exactly the divisors of their **gcd**.

**Common mistake.** Requiring all counts to be *equal*, or using the *minimum* count as the group size:
counts 4 and 6 work with `x = 2` although neither condition holds.

**Computing the gcd of many numbers.** Fold: `g = gcd(g, c)` starting from 0 (`gcd(0, c) = c`). Euclid's
algorithm takes O(log) steps per pair.

**The exhaustive alternative** tries every `x` from 2 to the smallest count: fine for the given sizes
(10⁴ cards) and a direct check of the gcd argument.

**gcd as "the largest common unit"** is the idea behind 1071 (gcd of strings), 1979, 2447 (subarrays with a
given gcd) and 365 (water and jug).

## Approaches

### 1. A group size x >= 2 works iff it divides every count: test whether the gcd of the counts is at least 2

**Complexity.** O(n + m log n) time for `m` distinct values.

**Choose it when** asked this question.

<!-- code: gcd_of_counts -->

### 2. Try every group size from 2 up to the smallest count

**Complexity.** O(n + m · smallest count).

<!-- code: try_every_group_size -->

## The general form

*A common divisor of several quantities: their gcd.*

- 914 X of a Kind in a Deck of Cards (gcd of the counts).
- 1071 Greatest Common Divisor of Strings.
- 1979 Find Greatest Common Divisor of Array.
- 365 Water and Jug Problem, 858 Mirror Reflection.
- 2447 Number of Subarrays With GCD Equal to K.

## Edge cases

- A single card (no group of size ≥ 2).
- Counts that are different but share a divisor (4 and 6).
- Counts that are coprime (2 and 3).
- Only one distinct value (possible iff its count is at least 2).

## Related problems

- 1071 Greatest Common Divisor of Strings, 1979, 365.
