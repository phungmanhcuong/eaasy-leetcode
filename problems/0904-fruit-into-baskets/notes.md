## The task

Trees stand in a row, each bearing one type of fruit. With **two baskets**, each holding one type, start at any
tree and pick one fruit from every tree while moving right, stopping at the first tree whose fruit fits no
basket. Return the maximum number of fruits collected.

## Background

**Strip the story:** *the longest contiguous subarray containing at most two distinct values.* A special case
of "longest substring with at most k distinct characters" (340, and 159 for k = 2).

**Variable sliding window.** Extend the right end one tree at a time, keeping a count per type inside the
window. When a third type appears, advance the left end (decrementing counts, deleting a type when its count
reaches 0) until two types remain. The window is then the longest valid one ending at `right`.

Why the window works: the constraint is **monotone**: every sub-window of a valid window is valid, and a
window that is invalid stays invalid when extended. So for each right end the best left end only moves right.

**Constant-state variant.** Because the limit is exactly two types, the window can be described by a few
variables: the last type, the other type, the length of the trailing run of the last type, and the current
window length. When a third type arrives, the new window is "the trailing run of the last type + this tree".
No map, one pass; harder to generalise to k types.

**Template for "longest window with a constraint":**

```text
for right in range(n):  add a[right]
    while window invalid:  remove a[left];  left += 1
    best = max(best, right − left + 1)
```

Used by 3 (no repeated character), 424 (at most k replacements), 1004 (at most k zeros), 1493, 2024.

## Approaches

### 1. Sliding window with a count per fruit type; shrink while more than two types are inside

**Complexity.** O(n) time, O(1) space (at most three keys).

**Choose it when** asked this question.

<!-- code: window_with_counts -->

### 2. Track the last two types, the length of the trailing run of the latest type, and the current window

**Complexity.** O(n) time, O(1) space, no hash map.

**Choose it when** showing the special structure of k = 2.

<!-- code: track_last_two_types -->

## The general form

*Longest window containing at most k distinct values:*

- 904 Fruit Into Baskets, 159 Longest Substring with At Most Two Distinct Characters (k = 2).
- 340 Longest Substring with At Most K Distinct Characters.
- 3 Longest Substring Without Repeating Characters (each value at most once).
- 992 Subarrays with K Different Integers (count: exactly k = at most k − at most k − 1).
- 1004 Max Consecutive Ones III, 424 Longest Repeating Character Replacement.

## Edge cases

- Fewer than three types in total (the whole array).
- A type that leaves the window and comes back later.
- All trees different (2).
- A single tree.

## Related problems

- 340, 159, 3 Longest Substring Without Repeating Characters, 992.
