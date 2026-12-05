## The task

Decide whether a string can be built by repeating one of its proper substrings two or more times.

## Background

A string with this property is **periodic**: there is a block length `p < n`, dividing `n`, with
`s[i] = s[i − p]` for all `i ≥ p`.

**1. Try the divisors.** Only lengths that divide `n` can be block lengths, and at most `n/2`. For each, verify
the periodicity in O(n). A number has few divisors, so this is fast; it is the direct translation of the
definition.

**2. The doubled-string trick.** `s` is periodic **exactly when** it occurs in `s + s` at a position other than
0 and `n`:

- if `s` = block repeated `k ≥ 2` times, then shifting by one block inside `s + s` shows another copy of `s`;
- conversely, an occurrence at a position `0 < p < n` means that `s` equals itself rotated by `p`, and a string
  that equals a non-trivial rotation of itself is a repetition of a block of length `gcd(p, n)`.

Removing the first and the last character of `s + s` eliminates exactly the two trivial occurrences, so the test
is one substring search:

```text
s in (s + s)[1 : −1]
```

**3. The KMP failure function.** A *border* is a proper prefix that is also a suffix. If the longest border has
length `b`, the string maps onto itself when shifted by `n − b`: that is its smallest **period**. The string is
a true repetition when that period **divides** `n` (and `b > 0`):

```text
"abcabcabc":  longest border "abcabc" (6)  →  period 3,  9 mod 3 = 0  →  true
"aabaaba":    longest border "aaba"  (4)   →  period 3,  7 mod 3 ≠ 0  →  false
```

The failure function is computed in O(n) (problem 28). The relation *period = length − longest border* is one
of the most useful facts about strings.

## Approaches

### 1. s is periodic exactly when it occurs inside (s + s) without its first and last character

**Complexity.** One substring search on a string of length 2n − 2: linear with a linear-time search.

**Choose it when** asked this question; be ready to argue both directions.

<!-- code: doubled_string -->

### 2. Try every divisor of the length as a period

**Complexity.** O(n · d(n)), where `d(n)` is the number of divisors of `n` (small).

**Choose it when** you want the solution that follows the definition.

<!-- code: try_divisors -->

### 3. KMP failure function: the longest border gives the smallest period

**Complexity.** O(n) time and space.

**Choose it when** the smallest period itself is wanted, or to show the border/period relation.

<!-- code: kmp_border -->

## The general form

*Periods, borders and rotations of a string:*

- 459 Repeated Substring Pattern (is the smallest period a proper divisor of the length?).
- 796 Rotate String (`goal` is a rotation of `s` ⟺ `goal` occurs in `s + s`).
- 28 Find the Index of the First Occurrence (the failure function).
- 214 Shortest Palindrome, 1392 Longest Happy Prefix (longest border).
- 686 Repeated String Match, 1071 Greatest Common Divisor of Strings (repetition counts and gcd of lengths).

## Edge cases

- Length 1 (no proper block).
- All characters equal (period 1).
- A string with a border whose implied period does not divide the length.
- Prime lengths (only period 1 is possible).

## Related problems

- 28 Find the Index of the First Occurrence in a String, 796 Rotate String, 686 Repeated String Match, 1071.
