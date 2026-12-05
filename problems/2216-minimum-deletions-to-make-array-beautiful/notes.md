## The task

An array is *beautiful* if its length is even and `nums[i] ≠ nums[i + 1]` for every even `i`. Deleting a number shifts
everything after it left. Return the fewest deletions.

## Background

**Think in pairs.** The array is a list of pairs (places 0–1, 2–3, …), and each pair must hold two different numbers.

**Greedy from the left.** Track how many numbers were deleted so far; that tells the current number's new place. If it
starts a pair and equals the next number, delete it; the next number then starts the pair instead. Deleting early never
hurts, because everything after just shifts.

**At the end,** if the length is odd, delete the last number too.

## Approaches

### 1. Walk left to right, tracking how many numbers were deleted so far; a number at an even place in the new array must differ from the next one, so delete it if it does not; finally delete one more if the length is odd

**Complexity.** O(n).

<!-- code: greedy_deletions -->

## The general form

*Deletions that shift later items: track the shift instead of really deleting.*

- 2216 Minimum Deletions to Make Array Beautiful.
- 26 Remove Duplicates from Sorted Array.

## Edge cases

- All numbers equal (everything is deleted).

## Related problems

- 26.
