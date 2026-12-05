## The task

In a string of uppercase letters you may change at most `k` characters to any other letter. Return the length
of the longest substring consisting of one repeated letter that can be obtained.

## Background

**Which windows are fixable?** A window can be turned into one repeated letter by keeping its **most frequent**
letter and changing all the others:

```text
changes needed = window length − (count of the most frequent letter in the window)
valid          ⟺   length − maxCount ≤ k
```

**The straightforward window: fix the target letter.** For one target letter the condition "at most `k`
non-target letters in the window" is monotone, so a standard sliding window (grow right, shrink left while
there are too many others) finds the longest window; run it for each of the 26 letters. This is problem 1004
(Max Consecutive Ones III) once per letter. O(26·n), and every step is obviously correct.

**The single-pass window, and its famous subtlety.** Keep counts for the current window and `maxCount`. Grow
right; if the window becomes invalid, move the left edge by **one** (the window slides instead of shrinking).
The subtle part: when a letter leaves on the left, the true maximum count inside the window may drop, and
`maxCount` is **not decreased**. This is deliberate and correct:

- the answer can only improve when a window with a **larger** `maxCount` appears (a longer valid window needs
  `length − maxCount ≤ k` with a bigger length, hence a bigger `maxCount`);
- so a stale, too-large `maxCount` can only make the test more permissive for windows that are no longer than
  the best one already found; it never lets the window grow beyond what some earlier, genuinely valid window
  justified.

`maxCount` is therefore "the largest count ever seen", the window's size is "the best length ever found", and
the window never shrinks. At the end its size is the answer.

**The general pattern: the non-shrinking window.** When only the **maximum length** is wanted, the left edge
needs to move at most one step per iteration (`if` instead of `while`): the window size acts as the running
record.

## Approaches

### 1. Sliding window: valid while length - (count of the most frequent letter) <= k

**Complexity.** O(n) time, O(26) space.

**Choose it when** asked this question; be ready to justify the stale `maxCount`.

<!-- code: window_max_count -->

### 2. For each letter, the longest window with at most k other letters

**Complexity.** O(26·n) time, O(1) space.

**Choose it when** you want the version that needs no subtle argument.

<!-- code: window_per_letter -->

## The general form

See the table in [problem 395](../0395-longest-substring-with-at-least-k-repeating-characters/README.md).
*Longest window with at most k "bad" elements:*

- 1004 Max Consecutive Ones III (bad = zeros).
- 424 Longest Repeating Character Replacement (bad = everything except the majority letter).
- 487 Max Consecutive Ones II, 1493 Longest Subarray of 1's After Deleting One Element (k = 1).
- 2024 Maximize the Confusion of an Exam (two letters: run 1004 twice).
- 2009 / 1838 Frequency of the Most Frequent Element (cost to level a sorted window ≤ k).

## Edge cases

- `k = 0` (the longest existing run).
- `k` at least the length (the whole string).
- The best window's majority letter differing from the overall most frequent letter.

## Related problems

- 1004 Max Consecutive Ones III, 2024 Maximize the Confusion of an Exam, 3 Longest Substring Without Repeating
  Characters, 340.
