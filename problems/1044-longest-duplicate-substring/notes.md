## The task

Return any longest substring that occurs **at least twice** in `s` (occurrences may overlap), or `""`.
`|s|` up to 3 · 10⁴.

## Background

Two standard tools are combined.

**1. Binary search on the length.** If a substring of length `L` occurs twice, so do its prefixes: "a
duplicate of length `L` exists" is **monotone** in `L`. Search the largest `L` for which it holds:
O(log n) questions of the form *is there a repeated substring of length exactly `L`?*

**2. Rolling hash (Rabin-Karp) for a fixed length.** Treat a window as a number in base `B` modulo a large
prime. Sliding the window by one position updates the hash in O(1):

```text
h_new = ( (h_old − s[i] · B^(L−1)) · B + s[i + L] ) mod p
```

Store the hashes seen so far in a hash map; a repeated hash signals a repeated substring. All `n − L + 1`
windows are processed in O(n).

**Collisions.** Different substrings may share a hash. Either make that astronomically unlikely (a modulus
near 2⁶¹, or two independent moduli) **or verify** each hit by comparing the two substrings. The solutions
here do both a strong hash and a verification, so the result is always correct and the verification almost
never runs in vain.

**Total cost.** O(n log n) expected.

**Alternatives.** A **suffix array** with the LCP array answers directly: the answer is the largest LCP of
two adjacent suffixes (O(n log n) to build). A **suffix automaton** gives O(n). Both are heavier machinery
than the search-plus-hash combination.

**The combination "binary search on a length + hashing"** also solves 718 (longest common subarray), 1062
(longest repeating substring), 1923 (longest common subpath), 187 (fixed length 10).

## Approaches

### 1. Binary search the length; a rolling hash (with verification) finds a repeated substring of a fixed length

**Complexity.** O(n log n) expected time, O(n) space.

<!-- code: binary_search_rolling_hash -->

## The general form

*Longest substring with a monotone property: binary search the length, test each length with a sliding
hash.*

- 1044 Longest Duplicate Substring.
- 1062 Longest Repeating Substring, 187 Repeated DNA Sequences.
- 718 Maximum Length of Repeated Subarray (hash or DP).
- 1923 Longest Common Subpath.
- 28 Find the Index of the First Occurrence in a String (Rabin-Karp for one pattern).

## Edge cases

- No repeated character (empty result).
- Overlapping occurrences (`aaaaa` → `aaaa`).
- The whole string periodic.
- Several longest duplicates (any is accepted).

## Related problems

- 187 Repeated DNA Sequences, 718, 1923, 28.
