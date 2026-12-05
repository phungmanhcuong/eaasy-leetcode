## The task

A graph has at most 14 nodes, each with a letter. Find the longest path (no node used twice) whose letters read the same forwards and backwards.
Return its number of nodes.

## Background

**Grow palindromes from the middle.** A palindrome path has a middle: one node (odd length) or an edge whose two letters match (even length). From
there, add one new neighbour at each end, with the same letter on both sides.

**State.** The set of used nodes plus the two ends. With 14 nodes there are at most `2¹⁴ · 14 · 14` states. A search over them finds every
palindrome path; the biggest set reached is the answer.

## Approaches

### 1. A palindrome path grows from its middle: start from every node (odd length) and every edge with equal labels (even length); add one neighbour at each end with the same label, keeping (used nodes, end a, end b) as the state; the largest set reached is the answer

**Complexity.** O(2ⁿ · n² · deg²) in the worst case.

<!-- code: grow_both_ends -->

## The general form

*Palindromes along paths: grow from the middle, one matching pair of ends at a time.*

- 3615 Longest Palindromic Path in Graph.
- 516 Longest Palindromic Subsequence.

## Edge cases

- No matching neighbours (1).

## Related problems

- 516.
