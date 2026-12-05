## The task

Given a binary array, return the length of the longest run of consecutive 1s obtainable by flipping **at
most `k`** zeros.

## Background

**Restate without flips:** *the longest subarray containing at most `k` zeros.* The flips are a budget; the
window may contain up to `k` "bad" elements.

**Variable sliding window.** Extend `right`; count zeros; while the count exceeds `k`, advance `left`. The
constraint is monotone (a sub-window of a valid window is valid), so the window after shrinking is the
longest valid one ending at `right`.

**The non-shrinking variant.** Only the **maximum** size matters, so the window never needs to become smaller
than the best seen so far. When the budget is exceeded, move `left` by exactly one (slide), keeping the size;
when it is not, the window grows. At the end the window's size, `n − left`, is the answer. The window may be
temporarily invalid, but its size always equals the best valid size found.

**Template (see [problem 904](../0904-fruit-into-baskets/README.md)):**

```text
for right:  add nums[right]
            while invalid: remove nums[left]; left += 1
            best = max(best, right − left + 1)
```

Instances: 487 (k = 1), 1493 (delete one element), 424 (replace at most k letters: the "bad" count is
`window − most frequent`), 2024 (maximise the confusion of an exam: run it for T and for F).

## Approaches

### 1. Sliding window containing at most k zeros; shrink from the left while the budget is exceeded

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: shrinking_window -->

### 2. Window that never shrinks: when the budget is exceeded slide it one step; its final size is the answer

**Complexity.** O(n) time, O(1) space, no inner loop.

**Choose it when** showing the "max window only grows" trick.

<!-- code: non_shrinking_window -->

## The general form

*Longest window with at most k violations:*

- 1004 Max Consecutive Ones III (k zeros).
- 487 Max Consecutive Ones II, 1493 Longest Subarray of 1's After Deleting One Element.
- 424 Longest Repeating Character Replacement.
- 2024 Maximize the Confusion of an Exam.
- 904 Fruit Into Baskets, 340 (at most k distinct).

## Edge cases

- `k = 0` (the longest existing run).
- `k` at least the number of zeros (the whole array).
- All zeros (`min(k, n)`).
- All ones.

## Related problems

- 487, 1493, 424 Longest Repeating Character Replacement, 2024.
