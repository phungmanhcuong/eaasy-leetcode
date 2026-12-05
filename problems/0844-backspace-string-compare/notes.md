## The task

Two strings describe key presses, where `#` is a backspace. Decide whether both produce the same text (a
backspace on empty text does nothing).

## Background

**A text buffer with backspace is a stack.** Typing a character pushes it; a backspace pops (if anything is
there). Build both texts and compare: O(m + n) time and memory. A `StringBuilder` or a list serves as the
stack.

**The follow-up: O(1) memory.** A backspace affects characters **before** it, so scanning from the left you
cannot know whether a character survives. Scanning **from the right** you can: keep a counter of pending
backspaces.

```text
'#'                      → skip += 1
a letter with skip > 0   → it is deleted;  skip −= 1
a letter with skip == 0  → it survives: this is the next character of the final text (from the end)
```

Run this on both strings in lockstep: find the next surviving character in each, compare, step left. The
strings are equal iff every pair matches and both run out at the same time.

*"Process from the end because the modifier comes after what it modifies"* is the same idea that simplified
726 (multipliers after groups) and is common with undo-style operations.

**Family.** Stack-as-undo: 1047 (remove adjacent duplicates), 2390 (remove stars), 71 (simplify path), 682
(baseball game).

## Approaches

### 1. Type each string into a stack, popping on '#', and compare the results

**Complexity.** O(m + n) time and space.

**Choose it when** asked this question.

<!-- code: build_with_stack -->

### 2. Scan both strings from the end, skipping characters cancelled by backspaces

**Complexity.** O(m + n) time, O(1) space.

**Choose it when** the follow-up asks for constant memory.

<!-- code: two_pointers_backwards -->

## The general form

*An "undo the previous item" character: a stack, or a backward scan with a skip counter.*

- 844 Backspace String Compare.
- 2390 Removing Stars From a String, 1047 Remove All Adjacent Duplicates In String.
- 71 Simplify Path (`..`), 1598 Crawler Log Folder.
- 682 Baseball Game (`C`).
- 1544 Make The String Great.

## Edge cases

- Backspaces on empty text.
- Both strings reducing to the empty text.
- Several backspaces in a row; backspaces at the very end.
- Texts of different final lengths.

## Related problems

- 2390 Removing Stars From a String, 1047, 71 Simplify Path, 1598.
