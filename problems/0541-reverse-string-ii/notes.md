## The task

For every block of `2k` characters counted from the start of a string, reverse the first `k` characters and
leave the next `k` as they are. If fewer than `k` characters remain at the end, reverse all of them; if between
`k` and `2k` remain, reverse the first `k`.

## Background

**One loop variable does the bookkeeping.** The three cases of the statement collapse into a single rule when
the loop advances **in steps of `2k`** and each iteration reverses the range

```text
[start, min(start + k, n))
```

- a full block: `start + k ≤ n`, reverse exactly `k` characters;
- between `k` and `2k` left: the same;
- fewer than `k` left: the `min` cuts the range at the end of the string.

Trying to handle the cases with separate branches and counters is how off-by-one errors enter; letting the step
size and one `min` encode the rules removes them.

**The reversal itself** is the converging two-pointer swap of problem 344, applied to a sub-range. Strings are
immutable in Java and Python: work on a character array or list.

The general habit: *when a rule repeats every `p` positions, iterate with step `p`* instead of testing
`i % p` inside a character-by-character loop.

## Approaches

### 1. Jump in steps of 2k and reverse the first k characters of each block

**Complexity.** O(n) time; O(n) for the mutable copy.

<!-- code: step_two_k -->

## The general form

See the two-pointer table in [problem 344](../0344-reverse-string/README.md). Reversals of sub-ranges:

- 541 Reverse String II (the first k of every 2k).
- 557 Reverse Words in a String III (each word).
- 151 Reverse Words in a String, 186 (the whole text, then each word).
- 25 Reverse Nodes in k-Group, 92 Reverse Linked List II (the same on linked lists).
- 189 Rotate Array (three reversals).

## Edge cases

- Fewer than `k` characters in total, or in the last block.
- A last block with between `k` and `2k` characters.
- `k = 1` (nothing changes).
- A length that is an exact multiple of `2k`.

## Related problems

- 344 Reverse String, 557 Reverse Words in a String III, 25 Reverse Nodes in k-Group, 189 Rotate Array.
