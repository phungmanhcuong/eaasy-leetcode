## The task

For each index `i`, remove `words[i]`. Among the remaining words, choose `k` of them so that their common prefix is as long as possible. Return
that length for every `i` (0 if fewer than `k` words remain).

## Background

**Sort the words.** Words that share a long prefix sit next to each other. The best common prefix of some `k` words is the best common prefix of
the first and last word of a window of `k` neighbours.

**Removing one word.** Say it sits at sorted position `p`.

- Windows that do not include `p` still work: a prefix maximum (windows ending before `p`) and a suffix maximum (windows starting after `p`).
- Windows that did include `p` now take one more word: `k + 1` neighbours with `p` strictly inside, whose first and last words are still the
  ends. A range maximum (sparse table) over those finds the best one.

## Approaches

### 1. After sorting, the longest prefix shared by some k words is the best common prefix of the first and last word of a window of k neighbours; when a word is removed, windows that skip it stay, and windows across it become k + 1 neighbours without it; prefix and suffix maximums plus a range maximum answer each removal

**Complexity.** O(S + n log n), with `S` the total length of the words.

<!-- code: sorted_windows -->

## The general form

*Common prefix of a group of strings: sort them, and only neighbours matter. "Remove one item" then becomes prefix / suffix / range maximums.*

- 3485 Longest Common Prefix of K Strings After Removal.
- 14 Longest Common Prefix.

## Edge cases

- Fewer than `k` words left (0).
- `k = 1` (the longest remaining word).

## Related problems

- 14.
