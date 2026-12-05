## The task

Start with the word `"a"`. Each operation appends a copy of the word in which every letter moves one step forward (`z` becomes `a`). Return
the `k`-th letter once the word is long enough.

## Background

**Just build it.** `k` is at most 500, so the word needs only about 9 doublings. For huge `k`, see
[problem 3307](../3307-find-the-k-th-character-in-string-game-ii/README.md).

## Approaches

### 1. k is small: start with 'a' and keep appending a copy where each letter moves one step forward, until the word has k letters

**Complexity.** O(k).

<!-- code: grow_word -->

## The general form

*Doubling strings: small `k` can be simulated; big `k` needs the binary trick.*

- 3304 Find the K-th Character in String Game I.
- 3307 Find the K-th Character in String Game II.

## Edge cases

- `k = 1` (`'a'`).

## Related problems

- 3307.
