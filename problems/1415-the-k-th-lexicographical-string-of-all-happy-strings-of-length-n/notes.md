## The task

A *happy string* uses only `a`, `b`, `c` and never has two equal letters next to each other. List all happy
strings of length `n` in alphabetical order and return the `k`-th one (or `""` if there are fewer than `k`).

## Background

**Count them.** The first letter has 3 choices; every later letter has 2 (anything but the previous letter).
So there are `3 · 2^(n−1)` happy strings, and exactly `2^(n−1)` start with each letter.

**Jump straight to the k-th one.** In alphabetical order, the strings come in blocks: all strings starting
with `a`, then with `b`, then with `c`. Block number `(k − 1) / 2^(n−1)` gives the first letter. Inside that
block, the same idea picks each next letter from its two options, with blocks half as big each time. No need
to list all the strings.

**Simpler alternative:** generate the strings in order by backtracking and stop at the `k`-th. With
`n ≤ 10` there are at most 1,536, so that is fast too.

**Related "k-th in order" problems:** 60 (k-th permutation), 440, 1641.

## Approaches

### 1. After the first letter there are 2^(n-1) strings per first letter (each later letter has 2 choices); pick each letter by skipping whole blocks

**Complexity.** O(n).

<!-- code: skip_blocks -->

## The general form

*Find the k-th item in a sorted list of combinations: count each block and skip whole blocks.*

- 1415 The k-th Lexicographical String of All Happy Strings of Length n.
- 60 Permutation Sequence.
- 440 K-th Smallest in Lexicographical Order.

## Edge cases

- `k` larger than the number of happy strings (`""`).
- `n = 1`.

## Related problems

- 60, 440.
