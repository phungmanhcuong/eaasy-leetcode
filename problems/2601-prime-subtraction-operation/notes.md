## The task

For each number you may, once, subtract a prime smaller than it. Can the array become strictly increasing?

## Background

**Make each number as small as possible.** Going left to right, a smaller number leaves more room for the ones after it. So
subtract the biggest prime that still keeps the number above the previous one: the biggest prime `p` with
`x − p > previous`.

If even the unchanged number is not bigger than the previous one, it is impossible.

## Approaches

### 1. Go left to right keeping the previous value; make each number as small as possible while still above it, by subtracting the largest prime p with x - p > previous; if even that leaves it too small, it is impossible

**Complexity.** O(n · max) with a sieve up to 1,000.

<!-- code: biggest_prime_below -->

## The general form

*Make a sequence increasing by lowering values: keep each one as low as the rules allow.*

- 2601 Prime Subtraction Operation.
- 2366 Minimum Replacements to Sort the Array.

## Edge cases

- A number that cannot be lowered enough.

## Related problems

- 2366.
