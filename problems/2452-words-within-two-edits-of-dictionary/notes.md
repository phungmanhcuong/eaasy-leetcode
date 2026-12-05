## The task

One edit changes one letter. Return the queries (in order) that can become some dictionary word with at most two edits.
All words have the same length.

## Background

**Count differing positions.** With at most 100 words of length 100 on each side, comparing every query with every
dictionary word is fast.

## Approaches

### 1. For each query, check the dictionary words one by one; keep the query if some word differs from it in at most 2 positions

**Complexity.** O(q · d · n).

<!-- code: count_differences -->

## The general form

*"Within k changes": count differing positions (Hamming distance).*

- 2452 Words Within Two Edits of Dictionary.
- 461 Hamming Distance.

## Edge cases

- No query matches (empty list).

## Related problems

- 461.
