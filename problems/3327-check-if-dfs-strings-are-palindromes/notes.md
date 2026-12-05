## The task

For a node `x`, `dfsStr(x)` visits its children in increasing order (recursively) and then adds `s[x]`. For every node, is its `dfsStr` a
palindrome?

## Background

**One string holds all the answers.** Run the DFS once from the root. Every subtree's `dfsStr` is a continuous piece of that long string (it is
written all at once). Remember where each piece starts and ends.

**Palindrome checks in O(1).** Manacher's algorithm finds, for every centre of the long string, how far the palindrome around it reaches. A
piece is a palindrome exactly when the palindrome around its centre reaches its ends.

## Approaches

### 1. One DFS from the root (children in increasing order) writes one long string; every subtree's string is a piece of it; Manacher's algorithm then tells for every piece whether it is a palindrome in O(1)

**Complexity.** O(n).

<!-- code: tour_and_palindromes -->

## The general form

*Many substring palindrome checks: Manacher once, then O(1) per check.*

- 3327 Check if DFS Strings Are Palindromes.
- 5 Longest Palindromic Substring.

## Edge cases

- A leaf (one letter: a palindrome).

## Related problems

- 5.
