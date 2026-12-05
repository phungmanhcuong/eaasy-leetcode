## The task

A word is *uncommon* if it appears **exactly once in one** of two sentences and **not at all in the other**.
Return all uncommon words (any order).

## Background

**Rewrite the definition.** "Once in one sentence, zero times in the other" is the same as "exactly once in
the two sentences **taken together**": the two counts sum to 1. So the sentences need not be kept apart:

```text
count all words of s1 and s2 in one map;   answer = the words with count 1
```

Seeing that a two-sided condition collapses into one aggregate saves the two maps and the cross-checks that a
literal reading suggests.

**Tokenising.** Words are separated by single spaces: `split(" ")`. With irregular whitespace use `split()`
(Python) or a regular expression (`\\s+` in Java).

**The pattern** (count, then filter by count) also answers 387 (first unique character), 1207 (unique numbers
of occurrences), 2085 (strings that appear once in each of two arrays: here two maps *are* needed, since the
condition is on each count separately).

## Approaches

### 1. Count the words of both sentences together; the uncommon ones have a total count of 1

**Complexity.** O(n + m) time and space.

<!-- code: count_all_words -->

## The general form

*Count occurrences, then select by the count:*

- 884 Uncommon Words from Two Sentences (total count 1).
- 2085 Count Common Words With One Occurrence (count 1 in each).
- 387 First Unique Character in a String.
- 819 Most Common Word, 692 Top K Frequent Words.
- 136 Single Number (XOR when every other count is exactly 2).

## Edge cases

- A word repeated within one sentence and absent from the other (not uncommon).
- The same word in both sentences.
- No uncommon word.

## Related problems

- 2085 Count Common Words With One Occurrence, 387, 819 Most Common Word.
