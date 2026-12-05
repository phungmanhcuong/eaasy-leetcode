## The task

Turn an absolute Unix path into its canonical form: one slash between names, no trailing slash, `.` removed,
`..` resolved by going up one directory (staying at the root when already there). Names made of other dot
patterns, such as `...`, are ordinary names.

## Background

**A path is a sequence of commands for a stack.** Reading the names left to right:

| Token | Meaning | Stack action |
|---|---|---|
| a name | enter that directory | push |
| `..` | go to the parent | pop (if not empty) |
| `.` or empty | stay | nothing |

The stack at the end *is* the canonical path. "The most recent thing is undone first" is what a stack models,
whether the things are brackets (20), function calls, or directories.

**Tokenise first, interpret second.** Splitting the string on `/` separates the two concerns: the split deals
with slashes (runs of slashes simply produce empty tokens), the loop deals with meaning. Mixing them in one
character-level loop is where the errors come from.

**Read the specification literally.** Only exactly `.` and exactly `..` are special. `...`, `..a` and `.git` are
names. A solution that tests "starts with a dot" or "consists of dots" is wrong, and the examples include such a
case for that reason.

**A stack that is also read from the bottom.** The result is printed bottom to top, so use a structure that
allows both ends: a `Deque` in Java (push/pop at the tail, iterate from the head), a list in Python.

## Approaches

### 1. Split on slashes, keep the directory names on a stack

**Complexity.** Time O(n), space O(n).

**Choose it when** asked this question.

> [!NOTE]
> Java's `Deque.pollLast()` returns null on an empty deque instead of throwing, which is exactly the "at the root,
> `..` does nothing" rule.

<!-- code: stack_of_names -->

### 2. Scan by hand and edit the output in place

Walk the string with the run-skipping loops of problem 58: skip slashes, read a name, act on it. The Java version
uses the output buffer itself as the stack: "pop" is cutting the buffer back to its last slash.

**Complexity.** Time O(n); no token array is built.

**Choose it when** allocation matters, or to show that a string builder can serve as a stack of segments.

<!-- code: manual_scan -->

## The general form

*Process tokens where some cancel the most recent kept token:* a stack.

- 20 Valid Parentheses: a closer cancels an opener.
- 844 Backspace String Compare, 1047 Remove All Adjacent Duplicates, 2390 Removing Stars From a String: a symbol
  deletes the previous character.
- 735 Asteroid Collision: a new item may cancel several earlier ones.
- 388 Longest Absolute File Path, 1598 Crawler Log Folder: directory depth as a stack or counter.

## Edge cases

- `..` at the root.
- Repeated slashes; a trailing slash; the path `/` alone.
- Names that look like dots but are not `.` or `..`.
- Everything cancels out (the result is `/`).

## Related problems

- 20 Valid Parentheses, 844 Backspace String Compare, 1598 Crawler Log Folder, 388 Longest Absolute File Path.
