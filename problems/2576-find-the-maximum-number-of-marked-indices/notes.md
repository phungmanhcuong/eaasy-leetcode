## The task

Repeatedly pick two unmarked indexes `i ≠ j` with `2 · nums[i] ≤ nums[j]` and mark both. Return the most indexes you can
mark.

## Background

**At most `n / 2` pairs,** and in a best answer the small partners can always be the smallest `n / 2` numbers and the big
partners come from the larger half (swapping in a smaller "small" or a larger "big" never breaks a pair).

**Two pointers.** Sort. Walk the lower half from the smallest up, and for each find the first unused number in the upper
half that is at least twice as big.

## Approaches

### 1. Sort; the best pairs match small numbers from the lower half with numbers from the upper half; walk both halves with two pointers, pairing whenever 2 * small <= big

**Complexity.** O(n log n).

<!-- code: halves_two_pointers -->

## The general form

*Most pairs under a "big enough partner" rule: sort, pair the lower half with the upper half.*

- 2576 Find the Maximum Number of Marked Indices.
- 881 Boats to Save People.

## Edge cases

- No pair works (0).

## Related problems

- 881.
