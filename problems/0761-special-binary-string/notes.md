## The task

A *special* binary string has equally many 0s and 1s, and every prefix has at least as many 1s as 0s. A move
swaps two **consecutive** special substrings. Return the lexicographically largest string obtainable.

## Background

**Read 1 as "(" and 0 as ")".** The definition is exactly that of a **balanced bracket sequence**: equal
counts, and no prefix closes more than it opens. Special substrings are balanced groups, and the move swaps
two adjacent groups.

**Structure.** A balanced sequence decomposes uniquely into top-level groups, each of the form
`( inside )` with `inside` balanced again:

```text
s = B₁ B₂ … B_m        B_i = 1 · inside_i · 0
```

- Swapping adjacent groups repeatedly can produce **any order** of `B₁ … B_m` (adjacent swaps generate all
  permutations).
- The inside of each group can be rearranged independently by the same rule.
- Nothing else is possible: a special substring can never straddle the boundary of a group partially (a group's
  outer `1` and `0` belong together).

**Algorithm.** Recursively: split into top-level groups (scan with a balance counter; a group ends when the
balance returns to 0), make each group's inside as large as possible, then **sort the groups in descending
order** and concatenate.

**Why descending order is optimal for concatenation.** For arbitrary strings, the best order needs the
comparator `a + b > b + a` (problem 179). For balanced groups, no group is a proper prefix of another (a
balanced group ends exactly when its balance first hits zero, so a prefix relation would force equality), and
in that case plain descending order agrees with the concatenation order.

**Cost.** Each level of nesting copies and sorts substrings: O(n²) in the worst case for n ≤ 50.

The same decomposition evaluates 856 (score of parentheses) and prints canonical forms of rooted trees: a
balanced string is a tree, groups are children, and sorting children gives a canonical representation (tree
isomorphism).

## Approaches

### 1. Split into top-level special blocks, maximise the inside of each recursively, sort the blocks in descending order

**Complexity.** O(n²) time. The recursion is O(n) deep, but each level copies its own substring, so deeply nested input keeps O(n²) characters in memory at once.

<!-- code: split_recurse_sort -->

## The general form

*Decompose a balanced sequence into top-level groups and recurse into each:*

- 761 Special Binary String (sort the groups).
- 856 Score of Parentheses (sum / double the groups).
- 1021 Remove Outermost Parentheses (strip each group's shell).
- 394 Decode String, 726 Number of Atoms (groups with multipliers).
- 179 Largest Number (ordering pieces for the largest concatenation).

## Edge cases

- A single group (only its inside can change).
- Equal groups (order irrelevant).
- Deep nesting (the recursion handles each level).
- Already maximal input.

## Related problems

- 856 Score of Parentheses, 1021 Remove Outermost Parentheses, 179 Largest Number, 678.
