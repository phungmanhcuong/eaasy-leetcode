## The task

Join the chunks into one string. A hyphen counts as part of a word only if it sits between two letters; spaces and other hyphens separate words. For
each query, count how often it appears as a whole word.

## Background

**Mark, then cut.** A character is part of a word if it is a letter, or a hyphen with a letter on both sides. Walk once and cut the string at every
other character. Count each word in a hash map; each query is one lookup.

**Join first.** A word can be split across chunks (`"wor"` + `"ld"`), so work on the joined string.

## Approaches

### 1. Join the chunks; mark spaces and hyphens that are not between two letters as separators; count every word between separators in a hash map and look up each query

**Complexity.** O(total length of chunks and queries).

<!-- code: split_words -->

## The general form

*Count whole-word matches: split once with the exact separator rule, then use a hash map.*

- 3926 Count Valid Word Occurrences.
- 819 Most Common Word.

## Edge cases

- Hyphens at the start or end, or two in a row (separators).

## Related problems

- 819.
