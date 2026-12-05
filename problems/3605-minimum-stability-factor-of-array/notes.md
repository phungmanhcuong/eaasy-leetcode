## The task

A subarray is *stable* if its numbers share a factor of at least 2 (gcd ≥ 2). You may change up to `maxC` numbers to anything. Make the longest
stable subarray as short as possible and return its length.

## Background

**Binary search the length `L`.** If every stable subarray can be kept to at most `L`, it can also be kept to anything bigger.

**Checking one `L`.** Every window of `L + 1` numbers must end up with gcd 1. Go left to right. When the window ending here still shares a factor and
none of its numbers was changed yet, change the current number (to 1). Changing the rightmost number also breaks as many later windows as possible.

**Window gcds fast.** A sparse table answers "gcd of a range" in O(1) (overlapping halves do not hurt a gcd).

## Approaches

### 1. Binary search the answer L; going left to right, whenever the L + 1 numbers ending here still share a factor (gcd >= 2) and none of them was changed, change the current one to 1 (the rightmost change helps the most later windows); a sparse table gives window gcds

**Complexity.** O(n log n).

<!-- code: search_and_break -->

## The general form

*"Fewest changes so no window has a property": greedy from the left, change the rightmost item of each bad window.*

- 3605 Minimum Stability Factor of Array.
- 2009 Minimum Number of Operations to Make Array Continuous.

## Edge cases

- Enough changes to break everything (0).

## Related problems

- 3574.
