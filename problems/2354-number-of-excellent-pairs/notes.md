## The task

A pair `(a, b)` of numbers from the array (order matters, `a = b` allowed, but only distinct pairs count) is *excellent*
if `bits(a OR b) + bits(a AND b) ≥ k`, where `bits` counts the 1s. Count the distinct excellent pairs.

## Background

**The bit identity.** For each bit position, `OR` and `AND` together count a bit as many times as `a` and `b` together
have it. So `bits(a OR b) + bits(a AND b) = bits(a) + bits(b)`.

**Only bit counts matter.** Remove duplicates, count the distinct numbers per bit count (0 to 30), and add
`count[x] · count[y]` for every pair of bit counts with `x + y ≥ k`.

## Approaches

### 1. bits(a OR b) + bits(a AND b) = bits(a) + bits(b); so only each distinct number's bit count matters: count numbers per bit count and add up the bucket pairs whose sum is at least k

**Complexity.** O(n + 30²).

<!-- code: bucket_by_bits -->

## The general form

*Simplify the condition first (here a bit identity), then count by buckets.*

- 2354 Number of Excellent Pairs.
- 2275 Largest Combination With Bitwise AND Greater Than Zero.

## Edge cases

- Duplicates in the input.
- A number paired with itself.

## Related problems

- 2275.
