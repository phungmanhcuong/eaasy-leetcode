## The task

Find the smallest index `i` where `s[i : i + m]` differs from `pattern` in at most one letter, or return −1.

## Background

**Match from both ends.** A window has at most one wrong letter exactly when (letters that match from its front) + (letters that match from its
back) ≥ `m − 1`.

**Z-function for both.** A Z-function on `pattern + "#" + s` gives, for every start, how many letters match from the front. Doing the same on
the reversed strings gives the matches from the back.

## Approaches

### 1. With a Z-function, find at each start how many letters match pattern from the front, and (on the reversed strings) how many match from the back; the window has at most one mismatch when front + back >= length - 1

**Complexity.** O(n + m).

<!-- code: prefix_and_suffix_match -->

## The general form

*"Match with at most one error": longest match from the front plus longest match from the back.*

- 3303 Find the Occurrence of First Almost Equal Substring.
- 28 Find the Index of the First Occurrence in a String.

## Edge cases

- Pattern of length 1 (any window works).

## Related problems

- 28.
