## The task

Decide whether a pattern matches a **whole** text. In the pattern, `.` stands for any one character, and `x*`
stands for zero or more copies of the element `x` before it (`x` is a letter or `.`).

## Background

**Why greedy fails and choices must be explored.** `a*` may take zero, one or many `a`s, and the right number
depends on the rest of the pattern: for text `aaa` and pattern `a*a` the star must stop after two. A matcher has
to try the alternatives.

**Why trying alternatives does not have to be exponential.** Whatever choices were made before, the remaining
question is always of the form *"does the rest of the text from position i match the rest of the pattern from
position j?"* There are only (m + 1)(n + 1) such questions. Answer each once and remember it: that is dynamic
programming, and it turns an exponential search into O(m·n).

**Two-sequence DP.** A table indexed by a position in each of two sequences is one of the most common DP shapes
(edit distance, longest common subsequence, wildcard matching, interleaving strings). The cell `(i, j)` is computed
from neighbours `(i−1, j−1)`, `(i−1, j)`, `(i, j−1)` or here `(i, j−2)`.

**The star rule.** Treat `x*` as one unit. It has two options:

- **zero copies:** drop the unit: `(i, j) ← (i, j − 2)`;
- **one more copy:** if `x` matches the current text character, consume that character and *keep the unit*:
  `(i, j) ← (i − 1, j)`. Keeping the unit is what lets it match again.

## Approaches

### 1. Table over (text position, pattern position)

`ok[i][j]` = the first `i` characters of the text match the first `j` of the pattern. Row 0 (empty text) is true
only for patterns made of `x*` units. Fill row by row with the two rules above; a plain character or `.` uses the
diagonal `(i − 1, j − 1)`.

**Complexity.** Time and space O(m·n) (at most 20 × 20 here). Two rows are enough if memory matters.

**Choose it when** asked this question and you can state the recurrence: no recursion, easy to trace by hand.

<!-- code: dp_bottom_up -->

### 2. Recursion with memo

The same recurrence read forwards: `match(i, j)` asks about the *suffixes* from `i` and `j`, looking one pattern
character ahead for a star.

**Complexity.** The same; only the states that are reachable get computed.

**Choose it when** you think of the problem as "try the options"; the memo is the only addition to the naive
recursion. Without the memo the last case in the list (many `a*`) takes exponential time.

<!-- code: memo_recursion -->

## The general form

*Match two sequences where an element of one may absorb several elements of the other:*

| Problem | Special element | Its rule |
|---|---|---|
| 10 (this one) | `x*` | `(i, j−2)` or `x` matches and `(i−1, j)` |
| 44 Wildcard Matching | `*` = any text | `(i, j−1)` or `(i−1, j)` |
| 72 Edit Distance | insert / delete / replace | `1 + min` of three neighbours |
| 1143 Longest Common Subsequence | skip in either | `max` of two neighbours, or diagonal + 1 |
| 97 Interleaving String | take from either source | `or` of two neighbours |

Real regex engines use the same two ideas: backtracking (approach 2 without the memo, hence "catastrophic
backtracking") or a state-set simulation of an automaton, which is this table processed one text character at a
time.

## Edge cases

- Empty text with a pattern of stars only.
- A star that must match zero times (`c*a*b` against `aab`).
- A star that must give characters back (`a*a` against `aaa`).
- `.*` followed by a required character.
- The match must cover the whole text, not a part of it.

## Related problems

- 44 Wildcard Matching, 72 Edit Distance, 1143 Longest Common Subsequence, 97 Interleaving String.
