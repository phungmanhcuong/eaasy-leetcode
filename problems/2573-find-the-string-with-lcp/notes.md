## The task

`lcp[i][j]` is the length of the longest common prefix of the suffixes starting at `i` and `j`. Given the table, return the
alphabetically smallest lowercase string that has it, or `""` if none exists.

## Background

**`lcp[i][j] > 0` means the letters at `i` and `j` are equal.** So the table tells which positions share a letter.

**Smallest string: hand out letters greedily.** Going left to right, the first position without a letter gets the next
unused letter (`a`, then `b`, …), and so does every later position that must equal it. Using a new letter as late as
possible keeps the string smallest.

**Then check everything.** The greedy step only used "is it positive". Rebuild the full table from the string
(`lcp[i][j] = lcp[i+1][j+1] + 1` if the letters match) and compare. Any difference means no string works.

## Approaches

### 1. lcp[i][j] > 0 means positions i and j hold the same letter; give each new group the next smallest letter, then rebuild the whole lcp table from the string and compare

**Complexity.** O(n²).

<!-- code: assign_then_check -->

## The general form

*Rebuild an object from a description: construct greedily from part of it, then verify against all of it.*

- 2573 Find the String with LCP.
- 2430 Maximum Deletions on a String.

## Edge cases

- More than 26 groups (`""`).
- A table that is not symmetric or has a wrong diagonal.

## Related problems

- 2430.
