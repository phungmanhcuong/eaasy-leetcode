## The task

Does every binary code of length `k` (all `2^k` of them) appear somewhere in the string `s` as a substring?

## Background

**Look at every window of length `k`.** Keep the window's bits as a number. Moving one step right means:
shift left, drop the bit that fell out (`& mask`), and add the new bit. That is O(1) per step instead of
cutting out a new substring each time.

Put each number in a set. The answer is yes when the set has `2^k` numbers.

**A quick "no".** There are only `n − k + 1` windows, so if that is less than `2^k`, some code must be
missing.

## Approaches

### 1. Slide a window of k bits, keeping its value as a number; collect the values in a set and check there are 2^k of them

**Complexity.** O(n) time, O(2^k) space.

<!-- code: rolling_code -->

## The general form

*All windows of a fixed length: update a number as the window slides (a rolling hash).*

- 1461 Check If a String Contains All Binary Codes of Size K.
- 187 Repeated DNA Sequences.

## Edge cases

- The string shorter than `k`.
- `k = 1`.

## Related problems

- 187.
