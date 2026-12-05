## The task

Count the **distinct** non-empty substrings that are some string written twice in a row ("echoes", like
`abcabc` = `abc` + `abc`).

## Background

**Try every start and every half-length.** An echo is fixed by where it starts and how long each half is.
There are O(n²) such pairs. The question is how fast we can test "are the two halves equal?" and how to
count each distinct echo once.

**Direct comparison** of the halves costs O(n) each: O(n³) total, and storing the strings costs memory.
Fine for small inputs, slow for n = 2000.

**Rolling hash: compare in O(1).** Precompute prefix hashes of the string. The hash of any substring is then
a quick formula, so comparing two halves is one comparison of numbers. Store each found echo by its hash (and
length) in a set to count distinct ones. O(n²) total.

**Hash collisions** (two different strings with the same hash) are extremely unlikely with a large prime
like 2⁶¹ − 1; when a real guarantee is needed, double-check equal hashes by comparing the characters.

**Related:** 1044 (longest duplicate substring), 187, 28 (Rabin-Karp), 459 (repeated substring pattern).

## Approaches

### 1. For every start and half-length compare the two halves with prefix hashes; store distinct echo strings by hash

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: rolling_hash_pairs -->

### 2. Compare the two halves directly and keep the distinct strings in a set

**Complexity.** O(n³) time (marked slow).

<!-- code: direct_compare -->

## The general form

*Compare many substrings fast: prefix hashes (Rabin-Karp).*

- 1316 Distinct Echo Substrings.
- 1044 Longest Duplicate Substring.
- 187 Repeated DNA Sequences.
- 459 Repeated Substring Pattern.

## Edge cases

- No echo (0).
- All letters equal (one echo per even length).
- Overlapping echoes of the same string (counted once).

## Related problems

- 1044, 187, 459.
