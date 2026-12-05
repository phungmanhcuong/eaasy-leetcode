## The task

Pick the longest list of words, in their original order, where every two neighbours in the list:

- have different groups,
- have the same length,
- differ in exactly one letter.

## Background

**Like the longest increasing subsequence.** `best[i]` is the longest valid list that ends with word `i`. Look at every earlier
word `j` that may come right before `i`, and take the best `best[j] + 1`.

**Getting the words back.** Remember which `j` gave the best value for each `i`. Then walk back from the best end.

**Checking.** Any longest valid list is accepted.

## Approaches

### 1. best[i] = longest valid list ending at word i; try every earlier word j that can come right before it (different group, same length, one letter different); remember j to rebuild the list

**Complexity.** O(n² · L).

<!-- code: dp_with_parent -->

## The general form

*Longest chain with a rule between neighbours: DP over the end item, and remember the previous item to rebuild it.*

- 2901 Longest Unequal Adjacent Groups Subsequence II.
- 300 Longest Increasing Subsequence.

## Edge cases

- Words of different lengths (never neighbours).

## Related problems

- 2900, 300.
