## The task

Let `base` be the infinite string `…zabcdefghijklmnopqrstuvwxyzabc…`. Given a string `s`, count the **distinct**
non-empty substrings of `s` that also occur in `base`.

## Background

A substring occurs in `base` exactly when each of its letters is the **successor** of the previous one in the
alphabet (with `z → a`). Finding such substrings is easy; the difficulty is **not counting the same string
twice** when it appears in several places of `s`.

**A valid string is determined by its last letter and its length.** Going backwards from the last letter, every
earlier letter is forced (`…, x, y, z` before `a`). So the set of all valid strings is in one-to-one
correspondence with pairs *(last letter, length)*.

**Therefore: per ending letter, only the longest run matters.** If the longest valid run in `s` that ends with
letter `c` has length `L`, then the valid substrings ending with `c` are exactly those of lengths `1 … L`
(shorter ones are suffixes of the longest, and any other run ending in `c` is itself such a suffix). That is
`L` distinct strings.

```text
answer = Σ over the 26 letters of  longest[c]
```

`longest[c]` comes from one scan that maintains the length of the valid run ending at the current position (the
"count subarrays ending here" bookkeeping of problem 413), taking the maximum per letter.

**The technique: count distinct objects through a canonical description.** Instead of storing the objects in a
set (O(n²) strings here), find parameters that identify each object uniquely and count the parameter values.
Problem 940 (distinct subsequences) uses "last character" in the same way.

**Wrap-around test:** `(cur − prev) mod 26 == 1`. In Java the `%` of a negative number is negative: add 26
first.

## Approaches

### 1. For each letter keep the longest consecutive run that ends with it; the answer is the sum

**Complexity.** O(n) time, O(26) space.

**Choose it when** asked this question.

<!-- code: longest_run_per_letter -->

### 2. Collect every valid substring in a set

**Complexity.** Up to O(n²) substrings (marked slow); the definition made executable and the reference for the
tests.

<!-- code: set_of_substrings -->

## The general form

*Count distinct substrings / subsequences with a property, without materialising them:*

- 467 Unique Substrings in Wraparound String (key: last letter + length).
- 940 Distinct Subsequences II (key: last letter; subtract the previous contribution of that letter).
- 1987 Number of Unique Good Subsequences (the same for binary strings).
- 828 Count Unique Characters of All Substrings (count by each character's contribution).
- 1698 Number of Distinct Substrings in a String (general case: trie, rolling hash or suffix structures).

## Edge cases

- A single letter repeated (only one distinct string).
- The wrap from `z` to `a`.
- A run longer than 26 letters (lengths above 26 still count: the strings are different).
- The same run occurring twice.

## Related problems

- 413 Arithmetic Slices, 940 Distinct Subsequences II, 828, 1698.
