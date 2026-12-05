## The task

Split a string into the largest number of chunks `c₁ c₂ … c_k` such that the sequence of chunks is a
palindrome: `cᵢ = c_{k+1−i}` for all `i`.

## Background

**Greedy: cut the shortest matching prefix and suffix.** Compare the prefix and suffix of lengths 1, 2, 3,
… of the remaining string; at the first length where they are equal, cut both off (two chunks) and continue
with the middle. If no proper prefix equals the suffix of the same length, the remainder is one middle
chunk.

**Why the shortest match is optimal.** Suppose the outermost chunks of some valid decomposition have length
`L`, while a shorter prefix `p` (length `l < L`) also equals the suffix of length `l`. The outer chunk `C`
occurs at both ends, so `C` starts with `p` (at the left end) and ends with `p` (at the right end).

- If `2l ≤ L`, then `C = p · m · p`, and each copy of `C` can be cut into `p`, `m`, `p`: the two outer
  chunks become six, and the sequence of chunks is still a palindrome.
- If the two copies of `p` overlap inside `C`, then `C` is periodic and can still be cut into shorter
  matching pieces (a shorter border of `C` exists, and the argument repeats).

So taking the shortest match never gives fewer chunks.

**Cost.** Each comparison is O(length) and the lengths tried sum to O(n²) in the worst case; `n ≤ 1000`.
With rolling hashes for the prefix and the suffix the comparisons become O(1): O(n) expected overall.

**Related palindromic decompositions.** 131 / 132 (partition into palindromes), 1745, 5 (longest
palindromic substring), 214 (shortest palindrome, by a prefix function), and the border / period theory
behind KMP (a matching prefix and suffix is a *border* of the string).

## Approaches

### 1. From both ends, cut off the shortest prefix that equals the suffix of the same length; repeat on the middle

**Complexity.** O(n²) time in the worst case, O(n) space.

<!-- code: greedy_shortest_chunks -->

## The general form

*Match the two ends of a string and recurse on the middle:*

- 1147 Longest Chunked Palindrome Decomposition (chunks).
- 125 Valid Palindrome, 680 Valid Palindrome II (single characters).
- 214 Shortest Palindrome (longest palindromic prefix).
- 1332 Remove Palindromic Subsequences.
- 28 / KMP (borders of a string).

## Edge cases

- No matching prefix and suffix (1 chunk).
- All letters equal (`n` chunks).
- An odd number of chunks (a middle chunk remains).
- A string that is two copies of a word (2 chunks, unless shorter matches exist).

## Related problems

- 131 Palindrome Partitioning, 214 Shortest Palindrome, 680.
