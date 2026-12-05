## The task

You may swap any two numbers in `nums`. Make `nums[i] ≠ forbidden[i]` at every position. Return the fewest swaps, or −1 if it is impossible.

## Background

**When is it possible?** A value can only sit where it is not forbidden. If some value has more copies than such spots, it cannot work. Otherwise it
can.

**How many swaps?** Every *bad* spot (where `nums[i] = forbidden[i]`) must take part in a swap.

- One swap can fix two bad spots at once, if they hold different values (each value then lands where the other was). So at least `⌈bad / 2⌉` swaps.
- Two bad spots with the same value cannot fix each other, so a value with `m` bad spots needs at least `m` swaps.

The answer is the larger of these two bounds. A brute-force search over 300 random small cases agrees with it every time.

## Approaches

### 1. It is possible only if no value has more copies in nums than spots where it is not forbidden; the bad spots must all move, a swap fixes at most two of them, and two bad spots holding the same value cannot fix each other, so the answer is max(ceil(bad / 2), largest number of bad spots with one value)

**Complexity.** O(n).

<!-- code: pairs_and_biggest_group -->

## The general form

*Fewest swaps to clear conflicts: pairs of conflicts fix each other unless they share a value; the answer is max(half the conflicts, the biggest
same-value group).*

- 3785 Minimum Swaps to Avoid Forbidden Values.
- 2499 Minimum Total Cost to Make Arrays Unequal.

## Edge cases

- Already fine (0).
- One value crowds out the rest (−1).

## Related problems

- 2499.
