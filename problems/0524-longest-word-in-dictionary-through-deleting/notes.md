## The task

Given a string `s` and a dictionary, return the **longest** dictionary word that can be formed by deleting
characters from `s` (that is, the word is a subsequence of `s`). Among words of the same length return the
alphabetically smallest; if none fits, return the empty string.

## Background

Two independent parts: **a test** and **a selection rule**.

**The test** is problem 392: a word is obtainable by deletions exactly when it is a **subsequence** of `s`,
checked by one greedy pass over `s` (advance in the word whenever the characters match).

**The selection rule** is "maximise the length, then minimise alphabetically". Two ways to apply it:

- **Scan and keep the best.** Go through the dictionary in any order, holding the best word so far. A word
  needs testing only if it would **beat** the current best (longer, or equally long and alphabetically
  smaller); that cheap comparison comes first and saves most of the O(n) scans.
- **Sort by the rule, take the first match.** Sort the words by (length descending, word ascending); the first
  one that passes the test is the answer. The sort costs O(d log d) comparisons.

The first avoids sorting altogether and is the better default; the second expresses the preference order
declaratively.

**Comparing by a composite key.** In Python `(len(w), best) > (len(best), w)` reads "longer, or the same length
and smaller": swapping the string components in the tuple turns "smaller is better" into a `>` comparison. In
Java write the two conditions out.

**For a large dictionary against one long `s`,** preprocess `s` (next-occurrence table or per-letter position
lists, problems 392 and 792) so that each word is tested in O(L) or O(L log n) instead of O(n).

## Approaches

### 1. Test every dictionary word with the subsequence scan; keep the best by (length, alphabet)

**Complexity.** O(d · (n + L)) in the worst case for `d` words; O(1) extra space.

**Choose it when** asked this question.

<!-- code: scan_and_keep_best -->

### 2. Sort the words by (longest first, alphabetical), return the first that is a subsequence

**Complexity.** O(d log d) string comparisons plus the tests.

**Choose it when** the order of preference should be stated once, as a sort key.

<!-- code: sort_then_first_match -->

## The general form

See the table in [problem 392](../0392-is-subsequence/README.md). Selecting the best candidate under a
lexicographic rule:

- 524 Longest Word in Dictionary through Deleting (subsequence test).
- 720 Longest Word in Dictionary (every prefix must be a word: sort + set, or a trie).
- 1178 / 792 (many words against one text).
- 2942-style filters (a simple predicate per word).

## Edge cases

- No word is a subsequence (return `""`).
- Several words of the maximal length.
- A word longer than `s`.
- A word with the right letters in the wrong order.

## Related problems

- 392 Is Subsequence, 720 Longest Word in Dictionary, 792 Number of Matching Subsequences, 522.
