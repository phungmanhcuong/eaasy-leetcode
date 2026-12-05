## The task

Same as [problem 3042](../3042-count-prefix-and-suffix-pairs-i/README.md), but with up to 10⁵ words: count the pairs `i < j` where
`words[i]` is both a prefix and a suffix of `words[j]`.

## Background

**Check prefix and suffix together.** A word `a` of length `L` is both a prefix and a suffix of `b` exactly when, for every `i < L`, the
`i`-th letter of `a` matches the `i`-th letter of `b`, **and** the `i`-th letter from the end of `a` matches the `i`-th letter from the
end of `b`.

**A trie of letter pairs.** Walk each word using the pair (`i`-th letter, `i`-th letter from the end) as the next step. Then `a` is a
prefix-and-suffix of `b` exactly when `a`'s path is the start of `b`'s path. So while inserting `b`, count the earlier words that ended
on the nodes it passes.

## Approaches

### 1. Walk each word from both ends at once, using the pair (i-th letter, i-th letter from the end) as the next trie step; a shorter word that is both a prefix and a suffix lies exactly on this path, so count the words that ended along it

**Complexity.** O(total length).

<!-- code: pair_trie -->

## The general form

*Prefix and suffix at the same time: a trie over pairs of (front letter, back letter).*

- 3045 Count Prefix and Suffix Pairs II.
- 3042 Count Prefix and Suffix Pairs I.

## Edge cases

- Equal words (they count as a pair).

## Related problems

- 3042.
