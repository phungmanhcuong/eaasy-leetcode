## The task

In second `s` you may do one thing:

- lower any `nums[i]` by 1, or
- set `nums[changeIndices[s]]` to 0, or
- mark **any** index whose value is 0, or
- do nothing.

Return the earliest second by which every index can be marked, or −1.

## Background

**Binary search the time `t`** again: more time never hurts.

**What "set to 0" buys.** Without it, index `i` costs `nums[i]` count-down seconds plus 1 marking second. With it, it costs 1 second to
set and 1 to mark: we save `nums[i]` seconds. It is best used at the index's **first** appearance, leaving the most room after it.

**Which indices to set?** Each set-to-0 needs a spare second later on to mark it. Walk the seconds **backwards**, counting spare seconds
seen so far:

- at an index's first appearance, choose to set it to 0 (add it to a min-heap);
- if there are now more chosen indices than spare seconds after this point, drop the one that saves the least; its second becomes spare.

**Final check.** The spare seconds must cover everything else: the marks of the chosen indices, plus count-downs and marks for the rest.
That is `sum(nums) + n − (what the chosen ones saved)`.

## Approaches

### 1. Binary search t; to check t, go backwards through the seconds: at an index's first appearance, try the 'set to 0' move (it needs a later spare second to mark); a min-heap keeps the chosen indices, and when there are too few spare seconds we give up the one that saves the least; then check the total time

**Complexity.** O(m log m · log n).

<!-- code: search_with_heap -->

## The general form

*Scheduling with "big shortcut moves" that each need a later slot: go backwards, keep the best shortcuts in a heap, drop the weakest when
slots run out.*

- 3049 Earliest Second to Mark Indices II.
- 630 Course Schedule III.

## Edge cases

- Not enough seconds at all (−1).
- Values already 0 (they only need a mark).

## Related problems

- 3048, 630.
