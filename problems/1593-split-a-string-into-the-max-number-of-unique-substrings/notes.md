## The task

Cut the string into pieces that are all **different** from each other. Return the most pieces possible.

## Background

**Try every way to cut, and undo.** From the current position, try each possible next piece. If it has not
been used yet, add it to the set, continue from after it, then remove it again and try a longer piece. This
is *backtracking*. The string has at most 16 letters, so there are at most 2¹⁵ ways to cut.

**Stop early when it cannot help.** If the pieces so far plus one piece per remaining letter cannot beat the
best answer found, give up on this branch.

**Related backtracking:** 131 (palindrome partitioning), 93 (restore IP addresses), 46.

## Approaches

### 1. Try every next piece starting at the current position, skip pieces already used, and recurse; stop early when even all remaining single letters cannot beat the best

**Complexity.** O(2ⁿ · n) in the worst case, O(n) extra space.

<!-- code: backtrack_cuts -->

## The general form

*Cut a string into pieces with a rule: backtrack over where the next cut goes.*

- 1593 Split a String Into the Max Number of Unique Substrings.
- 131 Palindrome Partitioning.
- 93 Restore IP Addresses.

## Edge cases

- All letters the same.
- All letters different (one letter per piece).

## Related problems

- 131, 93.
