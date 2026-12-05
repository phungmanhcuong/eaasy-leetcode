## The task

A *happy prefix* is a prefix that is also a suffix (but not the whole string). Return the longest one, or
`""`.

## Background

**This is exactly what the KMP "prefix function" computes.** For each position `i`, `pi[i]` is the length of
the longest proper prefix of `s[0..i]` that is also a suffix of it. The answer is `pi[n − 1]`.

**How it is built in O(n).** Suppose the best match for `s[0..i−1]` has length `k`. If `s[i]` equals
`s[k]`, the match grows to `k + 1`. If not, try the next shorter candidate, which is `pi[k − 1]` (the longest
prefix that is also a suffix of the current match), and repeat. Each step backward undoes earlier growth, so
the total work is linear.

**Why not compare every length?** Checking each length directly costs O(n²) for strings like `aaaa…a`.
Rolling hashes also give O(n) (compare prefix and suffix hashes of each length), with a small chance of
collision.

**The prefix function also powers** KMP string search (28), 214 (shortest palindrome), 459 (repeated
substring pattern), 1316.

## Approaches

### 1. Compute the KMP prefix function; its last value is the length of the longest prefix that is also a suffix

**Complexity.** O(n) time and space.

<!-- code: prefix_function -->

## The general form

*Prefixes that are also suffixes (borders): the KMP prefix function.*

- 1392 Longest Happy Prefix.
- 28 Find the Index of the First Occurrence in a String.
- 214 Shortest Palindrome.
- 459 Repeated Substring Pattern.

## Edge cases

- One letter (`""`).
- All letters equal (length n − 1).
- Overlapping prefix and suffix (`ababab` → `abab`).

## Related problems

- 28, 214, 459.
