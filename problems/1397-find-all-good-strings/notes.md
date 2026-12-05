## The task

Count the strings of length `n` that are alphabetically **between `s1` and `s2`** (inclusive) and do **not**
contain the word `evil` anywhere. Answer modulo 10⁹ + 7.

## Background

There are far too many strings to list (26⁵⁰⁰). Build them **one letter at a time** and count, remembering
only what the future needs.

**What does the future need to know?**

1. **Am I still equal to `s1` so far?** Then the next letter may not be smaller than `s1`'s next letter.
   Once a letter is larger, the lower bound no longer matters.
2. **Am I still equal to `s2` so far?** Same idea for the upper bound.
3. **How much of `evil` is matched at the end right now?** For example, after `...le` with `evil = "leet"`,
   2 letters are matched.

This is the "digit DP" idea (counting numbers below a bound, digit by digit) with **two** bounds and an extra
piece of state.

**Updating the match: KMP.** When a letter is added, the matched part either grows by one, or it fails and
falls back to a shorter part of `evil` that still matches (for `evil = "aab"`, after `aa` + `a` you still
have `aa` matched). The KMP prefix function gives this fallback; precompute a table
`next[matched][letter]`. If the match reaches the full length of `evil`, that string is discarded.

**Size.** `n · 2 · 2 · |evil|` states with 26 letters each: about 2.6 million steps for the largest input.

**Related:** 902, 1012 (digit DP with one bound), 1392 and 28 (the KMP prefix function), 1316.

## Approaches

### 1. Build the string letter by letter; the state is (position, still equal to s1, still equal to s2, how much of evil is currently matched); KMP tells how the match changes

**Complexity.** O(n · |evil| · 26) time, O(n · |evil|) space.

<!-- code: digit_dp_kmp -->

## The general form

*Count strings between two bounds that avoid a pattern: digit DP with "still equal to the bound" flags plus a
pattern-matching state (KMP).*

- 1397 Find All Good Strings.
- 902 Numbers At Most N Given Digit Set, 1012 Numbers With Repeated Digits.
- 1392 Longest Happy Prefix (the prefix function).

## Edge cases

- `s1` equal to `s2`.
- The bounds themselves contain `evil`.
- `evil` that overlaps itself (`aa`).
- `evil` longer than `n` (nothing is excluded).

## Related problems

- 902, 1012, 1392.
