## The task

Count how many of the given words are subsequences of `s` (duplicates among the words count each time).
`s` has up to 5 · 10⁴ characters and there are up to 5000 words of length ≤ 50.

## Background

The two-pointer subsequence test of problem 392 costs O(|s|) **per word**: 5000 × 50 000 = 2.5 · 10⁸ steps.
Both improvements exploit that the text is shared by all the words.

**1. Process all words in one pass over `s` (waiting lists).** Every word is, at any time, *waiting for one
specific letter*: its next unmatched one. Keep 26 buckets, one per letter, holding the words that wait for it.
Read `s` once; for the current letter take its bucket, advance each word in it by one position, and move the
word to the bucket of its new next letter (or count it as matched if it is finished).

Each letter of each word is handled exactly once: **O(|s| + total length of the words)**. Detach the bucket
before iterating it: a word like `aa` re-enters the bucket it came from and must wait for the *next* `a`.

This is a tiny version of how many patterns are matched against one text simultaneously (the idea behind
Aho-Corasick).

**2. Index the text, then answer each word quickly.** Record, for every letter, the sorted list of its
positions in `s`. To match a word, keep the first allowed position `start`; for each letter, **binary-search**
its position list for the first index ≥ `start`, and continue after it. O(|word| · log |s|) per word,
independent of the length of `s`: the standard answer to the follow-up of problem 392 ("many queries against
the same text"). A table `next[i][c]` (next occurrence of `c` at or after `i`) removes even the logarithm at
the cost of 26·|s| memory.

**Also worth doing:** identical words can be grouped (a `Counter`) and tested once.

## Approaches

### 1. Bucket every word by the letter it waits for; one pass over s advances the words in the matching bucket

**Complexity.** O(|s| + Σ |word|) time, O(number of words) space.

**Choose it when** asked this question.

<!-- code: waiting_buckets -->

### 2. Index the positions of each letter in s; match each word by jumping with binary search

**Complexity.** O(|s| + Σ |word| · log |s|) time, O(|s|) space.

**Choose it when** the words arrive later, one at a time.

<!-- code: positions_binary_search -->

## The general form

*Many subsequence queries against one text: preprocess the text, or advance all queries together.*

- 392 Is Subsequence (one query: two pointers; follow-up: this problem).
- 792 Number of Matching Subsequences.
- 524 Longest Word in Dictionary through Deleting (subsequence test per word, pick the best).
- 1055 Shortest Way to Form String (repeated greedy matching with the `next` table).
- 727 Minimum Window Subsequence, 2014 (subsequence DP / search).

## Edge cases

- Duplicate words (each counts).
- A word needing more copies of a letter than `s` contains.
- Words with repeated adjacent letters (the bucket must be detached before it is refilled).
- A word longer than `s`.

## Related problems

- 392 Is Subsequence, 524 Longest Word in Dictionary through Deleting, 1055 Shortest Way to Form String.
