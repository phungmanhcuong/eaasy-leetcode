## The task

You may pick one value and remove all its copies (the array must not become empty), or remove nothing. Then return the largest subarray sum.

## Background

**Only negative values are worth removing.** Removing a value of 0 or more can only lower sums.

**Removing = setting to 0.** In a sum, a removed number and a 0 count the same. So "remove all copies of `x`" becomes "set them to 0".

**A segment tree for max subarray sum.** Each node keeps its total, its best prefix, its best suffix and its best inside piece. Changing one
number updates `log n` nodes. For each negative value, set its copies to 0, read the best sum at the root, then put them back. Each position
changes twice, so the total work is O(n log n).

**All numbers negative.** Then any sum is at most the largest number, and removing values does not help. Return the largest number. (This also
keeps the 0s from a removal from being counted as a real answer.)

## Approaches

### 1. Removing a value works like setting it to 0 in the max-subarray sum (only negative values are worth removing); a segment tree that keeps sum, best prefix, best suffix and best inside lets us zero out all copies of one value, read the answer, and restore them

**Complexity.** O(n log n).

<!-- code: zero_out_each_value -->

## The general form

*Max subarray sum under point changes: a segment tree with (total, best prefix, best suffix, best).*

- 3410 Maximize Subarray Sum After Removing All Occurrences of One Element.
- 53 Maximum Subarray.

## Edge cases

- All numbers negative.
- Only one distinct value.

## Related problems

- 53.
