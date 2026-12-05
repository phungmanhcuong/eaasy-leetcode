## The task

Changing `s[i]` into `t[i]` costs `|s[i] − t[i]|` (difference of character codes). Return the maximum
length of a **substring** of `s` that can be changed into the corresponding substring of `t` with total
cost at most `maxCost`.

## Background

**Reduce to an array problem.** Let `cost[i] = |s[i] − t[i]|`. The question is: *the longest subarray of
`cost` with sum ≤ `maxCost`.*

**Non-negative numbers ⇒ sliding window.** All costs are ≥ 0, so extending a window never lowers its sum
and shrinking never raises it: the constraint is monotone. Extend the right end; while the sum exceeds the
budget, advance the left end. The window after shrinking is the longest valid one ending at `right`.

Each index enters and leaves the window once: O(n).

**If costs could be negative**, the window argument fails and prefix sums with a monotonic deque (862) or
an ordered structure are needed.

**Template (see [problem 904](../0904-fruit-into-baskets/README.md)).** The same loop with a different
"window is invalid" test: 1004 (zeros > k), 3 (a repeated character), 209 (sum ≥ target: shortest
instead of longest), 713 (product < k), 1493.

## Approaches

### 1. Sliding window over the per-position change costs: shrink while the total exceeds the budget

**Complexity.** O(n) time, O(1) space.

<!-- code: sliding_window -->

## The general form

*Longest window whose (non-negative) cost stays within a budget:*

- 1208 Get Equal Substrings Within Budget.
- 1004 Max Consecutive Ones III, 424 Longest Repeating Character Replacement.
- 209 Minimum Size Subarray Sum (shortest window reaching a sum).
- 713 Subarray Product Less Than K.
- 2024 Maximize the Confusion of an Exam.

## Edge cases

- `maxCost = 0` (the longest run of equal positions).
- A single position more expensive than the whole budget (the window becomes empty there).
- Identical strings.

## Related problems

- 1004, 209, 713, 3 Longest Substring Without Repeating Characters.
