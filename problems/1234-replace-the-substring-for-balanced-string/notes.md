## The task

A string of length `n` (a multiple of 4) over `Q W E R` is *balanced* if each letter occurs `n / 4` times.
Return the minimum length of a **substring** that can be replaced (by any string of the same length) to
make the whole string balanced.

## Background

**Look at what stays, not at what is replaced.** The window can be rewritten arbitrarily; the letters
**outside** it are fixed. The string can be balanced iff, outside the window, **no letter occurs more than
`n / 4` times**: the window then has exactly enough room to top every letter up to its quota (the missing
amounts add up to the window length).

So: *find the shortest window whose complement respects the quotas.*

**Sliding window on the complement counts.** Start with the counts of the whole string (empty window). Move
`right` forward, removing `s[right]` from the outside counts; while the outside counts fit, record the
window length and shrink from the left (returning `s[left]` to the outside). Enlarging the window can only
help, shrinking can only hurt: the monotonicity that a two-pointer scan needs.

**Shortest-window template** (the mirror of the longest-window one in
[problem 904](../0904-fruit-into-baskets/README.md)):

```text
for right:  add s[right] to the window
            while the window is valid:  record;  remove s[left];  left += 1
```

Instances: 76 (minimum window substring), 209 (minimum size subarray sum), 1658 (reduce x to zero: the
complement trick again), 2516 (take k of each character from left and right: the complement is a window).

## Approaches

### 1. Find the shortest window such that, outside it, no letter occurs more than n / 4 times

**Complexity.** O(n) time, O(1) space.

<!-- code: window_with_outside_counts -->

## The general form

*A condition on everything outside a contiguous block: slide the block, maintain the outside counts.*

- 1234 Replace the Substring for Balanced String.
- 2516 Take K of Each Character From Left and Right.
- 1658 Minimum Operations to Reduce X to Zero.
- 76 Minimum Window Substring, 209 Minimum Size Subarray Sum.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- Already balanced (0).
- All four positions the same letter (`n − n/4`).
- Surplus letters scattered across the string (the window must span them).

## Related problems

- 76 Minimum Window Substring, 2516, 1658.
