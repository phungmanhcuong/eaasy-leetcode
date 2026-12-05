## The task

A *group* is a maximal run of equal consecutive characters. Return the `[start, end]` intervals of all groups
of length **3 or more**, in order.

## Background

**Splitting a string into runs** is the basic scanning skill behind run-length encoding. The dependable form:

```text
start = 0
for i in 0 … n − 1:
    if i is the last index, or s[i] != s[i + 1]:        the run [start, i] ends here
        handle the run
        start = i + 1
```

**Detect the end of a run by looking one character ahead**, with "end of string" treated as a change. This
handles the final run inside the loop: the alternative ("detect a change by looking back") needs a duplicate
of the handling code after the loop, the usual place for a forgotten last group.

`itertools.groupby` (Python) produces the same runs; the explicit scan also gives the indices directly.

The same loop underlies 443 (string compression), 38 (count and say), 1446 (longest run), 696 (adjacent runs),
809 and 925 (comparing runs of two strings).

## Approaches

### 1. Scan the string, closing a run whenever the character changes or the string ends

**Complexity.** O(n) time, O(1) extra space.

<!-- code: scan_runs -->

## The general form

*Process maximal runs of equal elements: close a run when the next element differs.*

- 830 Positions of Large Groups.
- 443 String Compression, 38 Count and Say.
- 1446 Consecutive Characters, 485 Max Consecutive Ones.
- 228 Summary Ranges (runs of consecutive integers).
- 809 Expressive Words, 925 Long Pressed Name.

## Edge cases

- A large group at the very end of the string.
- Groups of exactly 2 (not large) and exactly 3 (large).
- The whole string as one group.

## Related problems

- 443 String Compression, 228 Summary Ranges, 1446 Consecutive Characters.
