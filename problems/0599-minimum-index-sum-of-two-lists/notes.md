## The task

Two lists of distinct strings are given (two people's favourite restaurants). Find the strings that appear in
**both** lists with the **smallest sum of their two indices**; return all of them if there is a tie.

## Background

**Index lookup by hash map.** For each string of the second list we need its position in the first: a map
*string → index* built from the first list answers in O(1). One scan over the second list then evaluates every
common string's index sum.

**Keeping "all minima" in one pass.** Track the best sum so far and a list of answers:

```text
smaller sum than the best:   replace the list with this string
equal sum:                   append
```

This is the standard pattern for collecting **every argmin** without a second pass (also used for "all modes" in
problem 501).

**An early exit.** Indices in the second list only grow, so once `j` exceeds the best sum found, no later
string can match or beat it.

**The other direction of thinking:** enumerate the candidate **sums** 0, 1, 2, … and, for each, the index pairs
with that sum; stop at the first sum that has a match. No extra memory, but up to O((m + n)²) string
comparisons. It is the "search in order of the objective" idea of problem 479, here mainly as a contrast.

## Approaches

### 1. Map the first list's strings to their indices; scan the second list keeping the smallest index sum

**Complexity.** O(m + n) expected time (plus string hashing), O(m) space.

**Choose it when** asked this question.

<!-- code: index_map -->

### 2. Try index sums in increasing order and stop at the first sum with a match

**Complexity.** O((m + n)²) comparisons in the worst case, O(1) extra space.

**Choose it when** memory is the only concern; otherwise it is the slower option.

<!-- code: by_index_sum -->

## The general form

*Join two lists on a key with a hash map, then optimise over the matches:*

- 599 Minimum Index Sum of Two Lists (minimise i + j).
- 1 Two Sum (the key is the complement).
- 349 / 350 Intersection of Two Arrays (all matches).
- 2260 Minimum Consecutive Cards to Pick Up, 219 Contains Duplicate II (minimise j − i for equal values).
- 1002 Find Common Characters (join on characters with counts).

## Edge cases

- Exactly one common string.
- Several common strings with the same index sum (return all).
- The best match late in one list and early in the other.

## Related problems

- 349 Intersection of Two Arrays, 1 Two Sum, 219 Contains Duplicate II, 2260.
