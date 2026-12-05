## The task

Write each number 1, 2, 3, … as a sum of distinct powers of two (its set bits), list those powers from small to large, and join all the
lists into one long array `big_nums`: `[1, 2, 1, 2, 4, 1, 4, 2, 4, 1, 2, 4, 8, …]`. Each query asks for the product of
`big_nums[from..to]` modulo `mod`. Indexes go up to 10¹⁵.

## Background

**Products of powers of two.** Every element is `2^e`, so a product is `2^(sum of exponents)`. So we need the sum of exponents of the
first `N` elements, for any `N`.

**Counting bits of 1..m.** For each bit position, the numbers 1..m switch that bit on and off in a regular pattern, so the count of set bits
(and their positions' sum) has a simple formula.

**Finding where element `N` falls.** Binary search the largest `m` whose numbers 1..m produce at most `N` elements. The remaining elements
come from the number `m + 1`: its lowest set bits, in order.

Then the answer is `2^(S(to + 1) − S(from)) mod mod`, with fast power.

## Approaches

### 1. Every element is a power of two, so a product is 2 to the sum of exponents; with per-bit counting, find how many numbers fit in the first N elements (binary search) and the sum of their exponents; add the low bits of the next number for the leftover elements

**Complexity.** O(q · 50²).

<!-- code: exponent_prefix -->

## The general form

*Huge index into a sequence built from numbers 1, 2, 3, …: count with formulas and binary search where index N falls.*

- 3145 Find Products of Elements of Big Array.
- 3007 Maximum Number That Sum of the Prices Is Less Than or Equal to K.

## Edge cases

- `mod = 1` (always 0).
- Indexes near 10¹⁵.

## Related problems

- 3007.
