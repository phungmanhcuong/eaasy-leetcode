## The task

Build a string by repeatedly taking the first letter of `word1` or of `word2`. Return the largest string (in
dictionary order) you can build.

## Background

**Take the bigger letter... but what about ties?** If the next letters differ, take the bigger one. If they are
equal, it matters which word you take it from: you want access to the bigger letters that come later.

**Compare the whole remaining strings.** Taking the first letter of the larger remaining string handles ties
correctly: it looks ahead until the two words differ. (An empty remaining string counts as smaller.)

**Cost.** Each comparison can take O(m + n), so O((m + n)²) in total: fine for 3,000 letters each.

**Related:** 321 (create maximum number), 179.

## Approaches

### 1. At each step take the next letter from the word whose remaining part is larger (comparing the whole remaining strings breaks ties correctly)

**Complexity.** O((m + n)²) time.

<!-- code: compare_suffixes -->

## The general form

*Merge two sequences into the largest result: compare the remaining suffixes, not just the next items.*

- 1754 Largest Merge Of Two Strings.
- 321 Create Maximum Number.

## Edge cases

- Equal first letters (look further ahead).
- One word runs out.

## Related problems

- 321.
