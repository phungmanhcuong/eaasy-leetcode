## The task

Like [4107](../4107-count-valid-suffix-sorts-i/), but compare with every window of `target` of length `n`: for each window, count the `i` where sorting
`nums[i..]` from largest to smallest gives that window.

## Background

**The three conditions, per window.**

- **Same numbers.** If the part before `i` matches, the parts from `i` hold the same numbers exactly when the whole of `nums` and the whole window do.
  That no longer depends on `i`; sliding counts over the windows check it.
- **Non-increasing tail.** The window's part from `i` must be non-increasing, so `i` must be at or after the start of the window's last non-increasing
  run (precomputed for every end of `target`).
- **Matching start.** `nums` and the window must agree before `i`, so `i` is at most their common prefix length. The Z-function on
  `nums + separator + target` gives that length for every window in O(n + m).

So the valid `i` form one range, and its length is the answer for that window.

## Approaches

### 1. For a window of target to work, nums and the window must hold the same numbers (sliding counts), the window's part from i must be non-increasing (i at or after the start of its last non-increasing run), and nums must match the window before i (i at most their common prefix length, from the Z-function); count the i in that range

**Complexity.** O(n + m).

<!-- code: windows_with_lcp -->

## The general form

*Compare a pattern with every window of a text: Z-function for common prefixes, sliding counts for "same multiset".*

- 4109 Count Valid Suffix Sorts II.
- 438 Find All Anagrams in a String.

## Edge cases

- `n = 1` (sorting one number changes nothing).

## Related problems

- 4107, 438.
