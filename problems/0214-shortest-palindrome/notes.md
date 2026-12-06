## The task

Add characters **in front of** a string to make it a palindrome, using as few characters as possible. Return the
resulting palindrome.

## Background

**Reduce it to "the longest palindromic prefix".** Suppose `s = P + R` where `P` is a palindrome. Then
`reverse(R) + P + R` is a palindrome, and it adds `|R|` characters. Conversely any palindrome obtained by adding
`k` characters in front leaves the first `n − k` characters of `s` as a palindromic prefix. So the fewest
additions correspond to the **longest prefix of `s` that is a palindrome**, and the answer is

```text
reverse(the rest) + s
```

**Finding the longest palindromic prefix in linear time.** Testing each prefix by itself is O(n²). The trick is
to translate "palindromic prefix" into "prefix that is also a suffix", which the KMP failure table (problem 28)
computes for every position:

```text
P is a palindromic prefix of s   ⟺   P is a prefix of s  and  P is a suffix of reverse(s)
```

(because reversing `s = P R` gives `reverse(R) P`, and `reverse(P) = P`). So build

```text
t = s + '#' + reverse(s)
```

and compute its failure table. The last entry is the length of the longest proper prefix of `t` that is also a
suffix of `t`: the longest prefix of `s` that is a suffix of `reverse(s)`. The separator `#`, a character that
does not occur in `s`, keeps that border from extending across the middle (without it `aaaa` would report a
border longer than `s`).

Turning a question into a border (prefix = suffix) question on a constructed string is a general string
technique: 459 Repeated Substring Pattern, 1392 Longest Happy Prefix, 28 itself.

**Other linear tools.** Manacher's algorithm (problem 5) gives the palindrome radius at every centre; the
longest palindrome that starts at index 0 is the answer. A rolling hash can compare each prefix with its reverse
in O(1).

## Approaches

### 1. KMP failure table on s + '#' + reverse(s)

**Complexity.** O(n) time and space.

**Choose it when** asked this question; it is the intended solution.

<!-- code: kmp_prefix -->

### 2. Shrink the candidate prefix with a two-pointer scan

Scan `j` from the end and advance `i` from the start whenever the characters match. Afterwards the longest
palindromic prefix lies entirely inside `s[0..i)` (every character of that prefix finds its partner during the
scan, so `i` moves at least that far). Everything from `i` on must be mirrored in front; then solve the same
problem for `s[0..i)`.

**Complexity.** Each round is O(n) and removes at least one character: O(n²) in the worst case, close to linear
on typical strings.

**Choose it when** you want a short solution without KMP; know its worst case.

<!-- code: two_pointer_recursion -->

### 3. Try each prefix length from the longest

**Complexity.** O(n²): n comparisons of up to n characters. With n = 5·10⁴ too slow in the worst case (marked
slow); the reference version.

**On LeetCode.** Accepted in both languages: 98 ms in Java, 71 ms in Python.

<!-- code: brute_force -->

## The general form

*Questions about prefixes that are also suffixes (borders), often after gluing strings together:*

| Problem | Construction |
|---|---|
| 28 Find the Index of the First Occurrence | `needle + '#' + haystack`: a border of length \|needle\| marks an occurrence |
| 214 Shortest Palindrome | `s + '#' + reverse(s)`: the last border is the palindromic prefix |
| 459 Repeated Substring Pattern | the last border of `s` tells its period `n − border` |
| 1392 Longest Happy Prefix | the last border of `s` itself |
| 796 Rotate String | search in `s + s` |

## Edge cases

- Empty string; one character.
- Already a palindrome (nothing is added).
- Only the first character is a palindromic prefix (`n − 1` characters are added).
- All characters equal (the separator matters).

## Related problems

- 28 Find the Index of the First Occurrence in a String, 5 Longest Palindromic Substring, 459 Repeated Substring
  Pattern, 1392 Longest Happy Prefix.
