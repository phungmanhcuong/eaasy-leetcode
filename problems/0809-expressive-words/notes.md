## The task

A word can be *stretched* by choosing a group of equal adjacent letters and adding copies so that the group
has **three or more** letters. Count the words that can be stretched (by any number of such operations) into
`s`.

## Background

**Compare run by run.** Stretching never changes the **sequence of letters of the runs**, only their lengths.
So write both strings as runs:

```text
heeellooo = h¹ e³ l² o³          hello = h¹ e¹ l² o¹
```

The word can become `s` iff they have the same sequence of run letters and, for each pair of runs with lengths
`k` (word) and `m` (s):

```text
m == k                         nothing to do
or   m > k  and  m ≥ 3         the group was extended to m (the result must have at least three letters)
```

A run can never shrink (`m < k` fails), and a run of length 2 in `s` can only come from a run of exactly 2
(`m = 2 > k = 1` fails: extending produces at least 3).

**Two implementations of the same comparison.**

- **Two pointers.** Advance through `s` and the word simultaneously, measuring the run at each pointer. At the
  end **both** strings must be exhausted (a word with extra runs, or missing ones, fails).
- **Explicit run-length encoding.** Encode each string as a list of `(letter, length)` pairs and compare the
  lists pairwise; the number of runs must match.

**Run-length encoding** is the right lens whenever a rule speaks about groups of equal adjacent characters:
443 (compress), 38 (count and say), 925 (long-pressed name: the same comparison with the rule `m ≥ k`), 696,
1446.

## Approaches

### 1. Walk both strings run by run; the runs must have the same letter and compatible lengths

**Complexity.** O(|s| + |word|) per word, O(1) extra space.

**Choose it when** asked this question.

<!-- code: two_pointers_runs -->

### 2. Run-length encode both strings and compare the encodings

**Complexity.** The same time, O(length) space.

**Choose it when** the encoding of `s` is reused for many words.

<!-- code: run_length_encode -->

## The general form

*Compare two strings by their runs of equal characters:*

| Problem | Rule per pair of runs (word k, target m) |
|---|---|
| 809 Expressive Words | m = k, or m > k and m ≥ 3 |
| 925 Long Pressed Name | m ≥ k |
| 443 String Compression, 38 Count and Say | produce the runs |
| 696 Count Binary Substrings | min of adjacent runs |
| 1957 Delete Characters to Make Fancy String | cap each run at 2 |

## Edge cases

- A group of exactly two in `s` (cannot be the result of stretching a single letter).
- A word with more copies in a group than `s`.
- A word with an extra or a missing group.
- Words equal to `s`.

## Related problems

- 925 Long Pressed Name, 443 String Compression, 38 Count and Say.
