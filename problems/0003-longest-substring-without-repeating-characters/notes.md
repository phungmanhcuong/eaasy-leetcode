## The task

Return the length of the longest contiguous part of a string in which no character appears twice.

## Background

**The sliding window.** A *window* is a contiguous part `s[left..right]`. Many questions ask for the longest (or
shortest, or the number of) windows with some property. Checking all O(n²) windows is wasteful when the property
is **monotone**: here, if a window has no repeated character, neither has any window inside it; if it has one,
every window that contains it has one too. Monotone properties allow this plan:

1. move `right` one step at a time, adding one character;
2. while the window is invalid, move `left` forward;
3. the window is now the longest valid one ending at `right`: record it.

`left` never moves backwards, so both pointers travel the string once: O(n) in total, although there is a loop
inside a loop. This "two pointers that only go forward" argument is called *amortised* analysis.

## Approaches

### 1. Sliding window, jump by last position

Remember for each character the index where it was last seen. When the new character was last seen inside the
window, the window must start right after that position: jump there in one step.

**The trap.** A remembered position can lie *before* the window (`abba`: at the second `a`, the first `a` is at
index 0 but the window already starts at 2). `left` must never move backwards: take the maximum (Java) or test
`last[c] >= left` (Python).

**Complexity.** Time O(n), one pass, no inner loop. Space: one entry per distinct character.

**Choose it when** asked this question; it is the tightest version.

> [!NOTE]
> The Java version uses an `int[128]` because the input is ASCII (letters, digits, symbols, spaces). For arbitrary
> Unicode text use a `HashMap<Character, Integer>`.

<!-- code: window_last_seen -->

### 2. Sliding window with a set, shrink step by step

Keep the characters of the window in a set. Before adding a character that is already inside, remove characters
from the left until it is gone.

**Complexity.** Time O(n): every character is added once and removed at most once. Same space.

**Choose it when** you want the general template: this shape (grow right, shrink left while invalid) solves the
whole family below, including the cases where no "jump" formula exists.

<!-- code: window_set -->

### 3. Brute force from every start

From every start index extend while characters are new.

**Complexity.** A run from one start is at most as long as the alphabet (128), so time is O(n × alphabet); with an
unbounded alphabet it is O(n²).

**Choose it when** a reference version is needed for a random-input test.

<!-- code: brute_force -->

## The general form

*Longest window in which a counter-based condition holds:*

```text
for right in range(n):
    add s[right] to the window state
    while the window is invalid:
        remove s[left]; left += 1
    best = max(best, right - left + 1)
```

Only the state and the word "invalid" change:

| Problem | Window state | Invalid when |
|---|---|---|
| 3 (this one) | set of characters | the new character is already inside |
| 159 / 340 at most k distinct characters | count per character | more than k distinct |
| 424 longest repeating character replacement | count per character | `length − max count > k` |
| 1004 max consecutive ones III | number of zeros | zeros > k |
| 209 minimum size subarray sum | sum | *shortest* form: shrink while valid, record inside the loop |

For "exactly k" questions, compute `atMost(k) − atMost(k − 1)` (992, 930).

## Edge cases

- Empty string; one character; a space is a character like any other.
- A repeated character whose earlier position is already outside the window (`abba`).
- The best window at the very end.

## Related problems

- 159, 340, 424, 1004, 209, 76 Minimum Window Substring, 992 Subarrays with K Different Integers.
