## The task

For each string, find its shortest substring that appears in **no other** string. On ties, take the alphabetically smallest. If there is
none, return `""`.

## Background

**The strings are short** (at most 20 letters, at most 100 strings). So list every substring of every string, and count in how many
different strings each one appears. A substring that appears in exactly one string belongs only to that string. For each string, pick its
best such substring.

## Approaches

### 1. For every substring, count how many different strings contain it; for each string, its answer is its shortest (then alphabetically smallest) substring found in only one string

**Complexity.** O(n · L³) with string slicing.

<!-- code: substring_owners -->

## The general form

*"Unique to this item": count how many items contain each candidate, keep the ones with count 1.*

- 3076 Shortest Uncommon Substring in an Array.
- 521 Longest Uncommon Subsequence I.

## Edge cases

- A string that is fully contained in another (`""`).

## Related problems

- 521.
