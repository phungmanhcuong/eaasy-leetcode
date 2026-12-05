## The task

The *k-beauty* of `num` is how many of its `k`-digit windows (read as numbers) are divisors of `num`. A window equal to 0
does not count. Return the k-beauty.

## Background

**Check every window.** A number has at most 10 digits.

## Approaches

### 1. Take every k-digit window of the number; count the ones that are not 0 and divide the number

**Complexity.** O(d · k) for `d` digits.

<!-- code: check_windows -->

## The general form

*Fixed-length windows of a string: check each.*

- 2269 Find the K-Beauty of a Number.
- 1876 Substrings of Size Three with Distinct Characters.

## Edge cases

- A window of zeros.

## Related problems

- 1876.
