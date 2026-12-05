## The task

Compress an array of characters **in place**: each run of equal consecutive characters becomes the character
followed by the run's length (omitted when the length is 1; a length of 10 or more is written as several digit
characters). Return the new length; the compressed text must be in the first cells of the array. Constant
extra space.

## Background

**Run-length encoding with a read pointer and a write pointer**: the in-place compaction of problems 26 / 27 /
80, where the "kept" output is produced per run instead of per element.

```text
read:   finds the end of the current run
write:  where the next output character goes
```

**Why writing never overtakes reading.** A run of length 1 produces 1 character; a run of length `L ≥ 2`
produces `1 + (number of digits of L)` characters, which is at most `L` (2 for L from 2 to 9, 3 for 10 to 99,
…). The output of each run fits inside the space of that run, so the write index is always ≤ the read index
and no unread input is overwritten. This property is what makes the in-place version possible, and it is
specific to the rule "omit the count 1": with counts written always, `"abc"` would grow to `"a1b1c1"`.

**Multi-digit counts** are split into separate characters: a run of 12 is written as `'1'`, `'2'`. Converting
the number to a string yields the digits in the right order; the conversion uses a few bytes at most (lengths
are at most 2000), which counts as constant space.

**Runs, not totals.** Equal characters in different places are different runs: `aaabba` ... `a3b2a`.

## Approaches

### 1. Read each run, write the character and the digits of its length

**Complexity.** O(n) time, O(1) extra space.

<!-- code: read_write_runs -->

## The general form

See the compaction table in [problem 26](../0026-remove-duplicates-from-sorted-array/README.md). Run-length
encoding and its relatives:

- 443 String Compression (in place).
- 38 Count and Say (apply run-length encoding repeatedly).
- 900 RLE Iterator, 604 Design Compressed String Iterator (decode on demand).
- 1313 Decompress Run-Length Encoded List.
- 1531 String Compression II (delete k characters to minimise the encoded length: DP).

## Edge cases

- Runs of length 1 (no digit).
- Runs of length 10 or more (several digits).
- The same character in separate runs.
- A single character.

## Related problems

- 38 Count and Say, 26 Remove Duplicates from Sorted Array, 900 RLE Iterator, 1531.
