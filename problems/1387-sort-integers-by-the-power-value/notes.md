## The task

The *power* of a number is how many steps it takes to reach 1 with the rule: halve an even number, turn an odd
number `x` into `3x + 1`. Sort the numbers `lo … hi` by power (then by value) and return the `k`-th one.

## Background

**Compute each power with a memo.** The sequences from different starting numbers quickly run into numbers
already seen, so remembering results (a dictionary from number to steps) saves a lot of work. The values in
the middle of a sequence can go above `hi`, so the memo is keyed by any number, not just the range.

**Then sort by `(power, value)`** and pick position `k − 1`.

**Background fact.** This is the famous Collatz problem. Nobody has proved that every starting number reaches
1, but it has been checked far beyond the numbers used here.

## Approaches

### 1. Compute each number's step count with a memo (the Collatz rule), sort by (steps, value), take the k-th

**Complexity.** O(n log n) for the sort plus the memoised step counts.

<!-- code: memo_power_then_sort -->

## The general form

*Sort by a value that is expensive to compute: cache it.*

- 1387 Sort Integers by The Power Value.
- 1356 Sort Integers by The Number of 1 Bits.
- 202 Happy Number.

## Edge cases

- A range of one number.
- Powers of two (very few steps).
- Ties in power (smaller value first).

## Related problems

- 1356, 202.
