## The task

A number is *almost missing* if it appears in exactly one subarray of length `k`. Return the largest such number, or −1.

## Background

**Count windows per position.** A position in the middle of the array lies in several windows of length `k`; only the first and last positions
lie in just one (when `1 < k < n`). So:

- `k = n`: there is one window, and every number counts. Return the largest.
- `k = 1`: each window is one number, so a number counts if it appears once.
- otherwise: only the first and the last number can count, and only if that value appears nowhere else.

## Approaches

### 1. If k = n every number is in the one window; if k = 1, numbers that appear once qualify; otherwise a number in the middle is in at least two windows, so only the first and last numbers can qualify, and only if they appear nowhere else

**Complexity.** O(n).

<!-- code: ends_only -->

## The general form

*"Appears in exactly one window": count how many windows cover each position; only the edges are covered once.*

- 3471 Find the Largest Almost Missing Integer.
- 2085 Count Common Words With One Occurrence.

## Edge cases

- `k = 1` and `k = n`.

## Related problems

- 2085.
