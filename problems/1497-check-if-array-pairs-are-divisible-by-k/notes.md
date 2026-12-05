## The task

The array has an even length. Can it be split into pairs so that every pair's sum is divisible by `k`?

## Background

**Only remainders matter.** A pair works when the two remainders (mod `k`) add up to 0 or to `k`. So:

- remainder 0 pairs with remainder 0: there must be an even number of them;
- remainder `r` pairs with remainder `k − r`: their counts must be equal.

**Remainder `k/2` (for even `k`) pairs with itself.** The rule "count[r] == count[k − r]" is automatically
true for it, so it seems to need its own even-count check. It does not: the array length is even, all other
remainders are used up in pairs, so whatever is left at `k/2` is also an even number.

**Negative numbers.** In Java, `−1 % 5` is `−1`, so use `((x % k) + k) % k`. Python's `%` already returns
a value from 0 to `k − 1`.

**Related:** 1010 (pairs of songs divisible by 60), 974, 2183.

## Approaches

### 1. Count remainders mod k; remainder r must pair with k - r, so their counts must match; remainder 0 needs an even count

**Complexity.** O(n + k) time, O(k) space.

<!-- code: remainder_counts -->

## The general form

*Pairs whose sum is divisible by k: count remainders and match r with k − r.*

- 1497 Check If Array Pairs Are Divisible by k.
- 1010 Pairs of Songs With Total Durations Divisible by 60.

## Edge cases

- Negative numbers.
- Remainder 0 with an odd count.
- Even `k` with remainder `k/2`.

## Related problems

- 1010.
