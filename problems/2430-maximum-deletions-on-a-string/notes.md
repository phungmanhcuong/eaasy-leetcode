## The task

One operation either deletes the whole string, or deletes its first `L` letters when those are exactly the same as the
next `L` letters. Return the most operations you can use to delete the whole string.

## Background

**DP from the back.** `most[i]` = the most operations for the suffix `s[i:]`. Either delete it all at once (1), or remove a
first part of length `L` that repeats right after it, and continue from `i + L`.

**When does a part repeat?** When the common prefix of `s[i:]` and `s[i + L:]` is at least `L`. These common prefix
lengths follow a simple rule: `lcp(i, j) = lcp(i + 1, j + 1) + 1` if `s[i] = s[j]`, else 0. Going from the back, only the
previous row is needed, so memory stays O(n).

## Approaches

### 1. most[i] = the most operations to delete s[i:]; you may remove the first L letters if the next L letters are the same, i.e. the common prefix of s[i:] and s[i+L:] is at least L; keep those common prefix lengths row by row from the end

**Complexity.** O(n²) time, O(n) space.

<!-- code: lcp_dp -->

## The general form

*"Does this part repeat right after?" for many pairs: a table of common prefix lengths.*

- 2430 Maximum Deletions on a String.
- 1062 Longest Repeating Substring.

## Edge cases

- All letters the same (one per operation).
- No repeats (1).

## Related problems

- 1062.
