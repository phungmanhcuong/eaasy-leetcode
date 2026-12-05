## The task

The count-and-say sequence starts with `"1"`. Each next term reads the previous one aloud, run by run:
`"1"` is "one 1" → `"11"`, which is "two 1s" → `"21"`, then "one 2, one 1" → `"1211"`, and so on. Return the
n-th term.

## Background

**Run-length encoding.** Replacing each run of equal symbols by *(count, symbol)* is the simplest compression
method (fax machines, bitmap images, the "RLE" in many file formats). The sequence of this problem applies that
encoding to its own output again and again.

**Grouping consecutive equal items** is the building block, and it has one standard loop shape, the
*two-index run scan*:

```text
i = 0
while i < n:
    j = i
    while j < n and a[j] == a[i]: j += 1     # a[i..j-1] is one run
    handle(a[i], j - i)
    i = j
```

Every element is visited once by `j`, so it is linear in spite of the nested loop. The alternative shape (one
index, a counter, and "flush when the symbol changes") needs the flush repeated after the loop or a sentinel; the
two-index shape has no such trap.

**Facts about the sequence** (Conway's "look-and-say"): the terms only contain the digits 1, 2 and 3, and each
term is about 30 % longer than the one before (the ratio tends to 1.3036…). So the n-th term has length
proportional to 1.3ⁿ: for n = 30 about 4 500 characters.

## Approaches

### 1. Build term after term by grouping runs

**Complexity.** The work for a term is linear in its length, and the lengths grow geometrically, so the total is
proportional to the length of the last term. Space: the last two terms.

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion on the previous term

The definition as written: `say(n) = encode(say(n − 1))`.

**Complexity.** The same time; recursion depth `n` (at most 30).

**Choose it when** you want the shortest code: in Python, `itertools.groupby` does the run grouping.

<!-- code: recursive -->

## The general form

*Process a sequence run by run:*

- 443 String Compression: the same encoding written back in place (read/write pointers, see problem 26).
- 228 Summary Ranges: runs of consecutive integers.
- 485 Max Consecutive Ones, 1446 Consecutive Characters: the longest run.
- 696 Count Binary Substrings: pairs of neighbouring runs.
- 900 RLE Iterator, 1313 Decompress Run-Length Encoded List: the decoding direction.

## Edge cases

- n = 1 (no step is applied).
- A run at the very end of a term must be written too.

## Related problems

- 443 String Compression, 271 Encode and Decode Strings, 228 Summary Ranges, 696 Count Binary Substrings.
