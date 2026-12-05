## The task

Given an area, return the dimensions `[L, W]` of a rectangle with that area such that `L ≥ W` and the
difference `L − W` is as small as possible.

## Background

**Divisors come in pairs around the square root.** If `W · L = area` with `W ≤ L`, then `W ≤ √area ≤ L`. As `W`
grows towards the square root, `L = area / W` shrinks towards it, so the difference `L − W` decreases.
Therefore the best pair has the **largest divisor that does not exceed the square root** as its width.

**So start at `⌊√area⌋` and walk downwards** until a divisor is found. The loop always terminates (1 divides
everything), and it runs at most `√area` steps: about 3 162 for the largest input.

Searching *upwards from 1* also finds all divisors, but must go all the way to the square root every time;
starting at the square root stops at the first hit, which is the answer.

**The fact used here**, *every divisor `d ≤ √n` has a partner `n / d ≥ √n`*, is the basis of trial division
(primality tests up to √n), divisor enumeration in O(√n), and the argument of problem 319 that only perfect
squares have an odd number of divisors.

**Floating point.** `sqrt` of an integer may land a hair above or below; an integer check after the conversion
(or an exact integer square root) removes the doubt.

## Approaches

### 1. Start at floor(sqrt(area)) and go down to the first divisor

**Complexity.** O(√area) time, O(1) space.

<!-- code: from_square_root -->

## The general form

*Work with divisor pairs (d, n/d) by scanning up to the square root:*

- 492 Construct the Rectangle, 1362 Closest Divisors (closest pair: scan down from the root).
- 507 Perfect Number, 1390 Four Divisors (sum or count divisors in O(√n)).
- 204 Count Primes, 2523 (primality by trial division or a sieve).
- 2427 Number of Common Factors, 1071 (divisors of a gcd).
- 319 Bulb Switcher (parity of the divisor count).

## Edge cases

- Area 1.
- A prime area (`[area, 1]`).
- A perfect square (`L = W`).
- The largest input.

## Related problems

- 1362 Closest Divisors, 507 Perfect Number, 367 Valid Perfect Square, 69 Sqrt(x).
