## The task

Return the longest string that every string of a list starts with; the empty string when there is none.

## Background

Put the strings under each other and read **columns**:

```text
f l o w e r
f l o w
f l i g h t
^ ^ x          the prefix ends at the first column that is not uniform or not complete
```

Three observations, one per approach:

1. The prefix ends at the first column where two strings differ or one string has ended.
2. "Common prefix" is an associative operation: `lcp(a, b, c) = lcp(lcp(a, b), c)`. So a running candidate can be
   narrowed string by string, and the work can also be split (divide and conquer, parallel).
3. In **dictionary order**, strings that share a prefix are neighbours, and the smallest and largest string of the
   list differ the most: their common prefix is the common prefix of the whole list.

## Approaches

### 1. Column by column

For each column of the first string, check all strings. Stop at the first mismatch or the end of any string.

**Complexity.** At most `(prefix length + 1) × n` comparisons, never more than S, the total number of characters.
It stops early when the prefix is short, which the other two do not. Space O(1).

**Choose it when** asked this question.

<!-- code: vertical_scan -->

### 2. Compare only the smallest and largest string

Find the minimum and maximum in dictionary order and compare those two.

**Why it is correct.** Let `p` be the common prefix of min and max, and suppose some string `s` between them does
not start with `p`. At the first position where `s` leaves `p`, its character is either smaller (then `s < min`) or
larger (then `s > max`): a contradiction.

**Complexity.** Finding min and max compares strings, O(S) in the worst case. No sort is needed; sorting would be
O(S log n).

**Choose it when** the list is already sorted (then it is just "first versus last"), or to show the ordering
argument.

<!-- code: min_max -->

### 3. Shrink a candidate prefix string by string

Start with the first string as the candidate; for each string, cut the candidate from the right until the string
starts with it.

**Complexity.** Not linear in the worst case. Each failed `startsWith` re-scans the candidate from its first
character, and each shrink removes one character and copies the rest. With `["aaa…abbb…b", "aaa…accc…c"]` (k
letters each) the candidate shrinks k times and every check reads k + 1 characters: O(m²) for a first string of
length m, on top of the O(S) for the checks that succeed. With m ≤ 200 this is irrelevant for the judge, but the
bound is O(S + m²), and the copies need O(m) memory. Shrinking by **binary search on the prefix length**, or
comparing character by character and cutting once, restores O(S).

**Choose it when** strings arrive one at a time (a stream): the candidate is the full state.

<!-- code: shrink_prefix -->

## The general form

*Prefix questions over a set of strings:*

- **One query on a fixed list:** the approaches above.
- **Many queries, or a changing set:** build a **trie** (208). The common prefix of all words is the path from the
  root while each node has exactly one child and is not the end of a word. The same structure answers "how many
  words start with …" (1804), autocomplete (1268) and longest common prefix of two chosen words.
- **Longest common prefix of suffixes of one string:** the Z-function and suffix arrays (1392, 3042).

## Edge cases

- A list with one string.
- An empty string in the list.
- One string is a full prefix of the others.
- No common first character.

## Related problems

- 208 Implement Trie, 1268 Search Suggestions System, 3042 Count Prefix and Suffix Pairs, 28 Find the Index of the
  First Occurrence in a String.
