## The task

Decide whether a pattern matches a **whole** text, where `?` stands for any single character and `*` for any
sequence of characters, including the empty one. (This is file-name "globbing".)

## Background

Compare with problem 10: there `*` repeated the element before it; here `*` is a wildcard on its own. The
two-sequence table is the same shape with a simpler star rule:

```text
p[j-1] == '*':   ok[i][j] = ok[i][j-1]      the star stands for nothing
                         or ok[i-1][j]      the star takes s[i-1] and stays available
otherwise:       ok[i][j] = ok[i-1][j-1] and (p[j-1] == '?' or p[j-1] == s[i-1])
```

**Why a greedy method exists here (and not in problem 10).** A star can absorb *anything*. So once the pattern up
to a star has matched some prefix of the text, the stars before it never need to be reconsidered: any extra
characters they might have taken can be taken by the later star just as well. Therefore only the **last** star
seen needs a return point. On a mismatch, stretch that star by one character and try again; with no star behind,
fail.

**Rolling the table.** Each row of the table depends only on the row above and on the current row to the left.
Keeping one row and one saved "diagonal" value brings the memory from O(m·n) to O(n). This row-rolling trick
applies to most two-sequence tables (72 Edit Distance, 1143 LCS).

## Approaches

### 1. Greedy with a return point at the last star

Walk both strings. On a star, record its position and the text position, and continue as if it were empty. On a
mismatch, go back to just after the star with the text position advanced by one.

**Complexity.** Worst case O(m·n) (a pattern like `*aaa…ab` against `aaa…a`), but typically linear. Space O(1).

**Choose it when** asked this question: the fastest and smallest; it is how simple glob matchers are written.

<!-- code: greedy_last_star -->

### 2. Table over (text position, pattern position), one row kept

**Complexity.** Time O(m·n) always (m, n ≤ 2000: four million cell updates), space O(n).

**Choose it when** you want the uniform method that also solves problem 10 and edit distance, or cannot justify
the greedy argument on the spot.

<!-- code: dp -->

## The general form

See the table in [problem 10](../0010-regular-expression-matching/README.md): two-sequence dynamic programming
where one element may absorb several of the other. The greedy shortcut "only the last wildcard needs a return
point" belongs to wildcards that can match *anything*; as soon as the repeated element is restricted (`a*` in
regular expressions) it no longer holds.

## Edge cases

- Empty text with a pattern of stars; empty pattern with non-empty text.
- A star that must stand for nothing; several stars in a row.
- A star that must be stretched more than once before the rest fits.
- Text used up while the pattern still has non-star characters.

## Related problems

- 10 Regular Expression Matching, 72 Edit Distance, 1143 Longest Common Subsequence.
