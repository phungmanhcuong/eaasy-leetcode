## The task

A subarray is *nice* if every two numbers in it have bitwise AND equal to 0 (no bit is shared). Return the length of the
longest nice subarray.

## Background

**No bit is used twice.** So the window's bits can be kept in one number, `used`. A new number fits when it shares no bit
with `used`.

**Sliding window.** If the new number clashes, drop numbers from the left. Since each bit belongs to exactly one number,
XOR removes exactly that number's bits.

## Approaches

### 1. In a nice subarray no bit appears twice, so the window's OR holds every bit exactly once; add numbers on the right, and drop numbers on the left (XOR them out) until the new number shares no bit with the window

**Complexity.** O(n).

<!-- code: window_or -->

## The general form

*Sliding window where the window's state is a set of bits.*

- 2401 Longest Nice Subarray.
- 3 Longest Substring Without Repeating Characters.

## Edge cases

- Every pair clashes (1).

## Related problems

- 3.
