## The task

A string consists of `(`, `)` and `*`, where each `*` may be read as `(`, `)` or the empty string. Decide
whether some reading makes the brackets valid.

## Background

Without stars, validity is checked with one counter of open brackets: it must never go negative and must end at
zero (problem 20 with one bracket type). A star makes the counter **uncertain**, and the insight is that the
uncertainty is always a *range*.

**Track the range of possible open counts.** Let `lo` and `hi` be the smallest and largest number of open
brackets any valid reading of the prefix can have.

| Character | lo | hi |
|---|---|---|
| `(` | +1 | +1 |
| `)` | −1 | −1 |
| `*` | −1 (as `)`) | +1 (as `(`) |

- If `hi < 0`, even the most generous reading has an unmatched `)`: **fail**.
- If `lo < 0`, clamp it to 0: a reading with a negative count is not valid, so the star that pushed it below
  zero is read as empty instead.
- At the end the string is valid iff 0 is achievable: `lo == 0`.

Why a range and not a set: every character changes the count by −1, 0 or +1, so the achievable counts have no
gaps: if two counts can be reached, every count between them can be reached too. O(n) time, O(1) space.

**The two-stack method** matches explicitly. Push positions of `(` and of `*` on separate stacks. A `)` takes a
`(` if one is available (keeping stars flexible), otherwise a star. At the end, each leftover `(` must be
closed by a star that lies **to its right**: pop both stacks together and compare positions.

**Other formulations:** two passes (left to right treating stars as `(`, right to left treating them as `)`;
both balances must stay non-negative), or an O(n²) / O(n³) DP: useful to know, unnecessary here.

## Approaches

### 1. Track the smallest and largest possible number of open brackets

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: open_count_range -->

### 2. Stacks of the positions of '(' and of '*'; match ')' first, then pair leftover '(' with later stars

**Complexity.** O(n) time and space.

**Choose it when** an explicit matching is easier to defend, or the pairs are needed.

<!-- code: two_stacks -->

## The general form

*Bracket validity as a running balance; wildcards turn the balance into an interval.*

- 20 Valid Parentheses (a stack; several bracket types).
- 678 Valid Parenthesis String (interval of balances).
- 921 Minimum Add to Make Parentheses Valid, 1249 Minimum Remove (repair using the balance).
- 2116 Check if a Parentheses String Can Be Valid (locked / unlocked positions: the same interval or two
  passes).
- 32 Longest Valid Parentheses, 22 Generate Parentheses.

## Edge cases

- A star before `(` cannot close it (`*(` is invalid).
- Stars used as nothing (`(*()`).
- More `(` than stars after them.
- Only stars.

## Related problems

- 20 Valid Parentheses, 2116 Check if a Parentheses String Can Be Valid, 921, 32 Longest Valid Parentheses.
