## The task

One operation picks two positions `i ≠ j` and sets `s[i] = s[i] OR s[j]` and `s[j] = s[i] XOR s[j]` (at the same time).
Can `s` become `target`?

## Background

**What the operation does to a pair:** `(0, 0) → (0, 0)`, `(1, 0) → (1, 1)`, `(0, 1) → (1, 1)`, `(1, 1) → (1, 0)`.

- With at least one 1, you can create more 1s and also remove 1s, but you can never get rid of the last 1.
- With no 1 at all, nothing ever changes.

**So** the answer is yes exactly when both strings contain a 1, or neither does.

## Approaches

### 1. The operation can move 1s around freely but can never remove the last 1 or create one from all zeros; so it works exactly when both strings contain a 1 or both contain none

**Complexity.** O(n).

<!-- code: both_have_ones -->

## The general form

*Reachability puzzles: find what the operation can never change.*

- 2546 Apply Bitwise Operations to Make Strings Equal.
- 2543 Check if Point Is Reachable.

## Edge cases

- All zeros in both.

## Related problems

- 2543.
