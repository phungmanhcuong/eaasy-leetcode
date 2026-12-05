## The task

Return the smallest number of single-character edits (insert a character, delete a character, replace a
character) that turn one word into another. This number is the *Levenshtein distance*.

## Background

**The canonical two-sequence DP.** Define the sub-problems on **prefixes**: `dist[i][j]` is the distance between
the first `i` letters of the first word and the first `j` letters of the second. Look at the last letters:

```text
equal:        dist[i][j] = dist[i-1][j-1]                       nothing to do for them
different:    dist[i][j] = 1 + min( dist[i-1][j-1],  replace the last letter
                                    dist[i-1][j],    delete the last letter of word1
                                    dist[i][j-1] )   insert the last letter of word2
```

with borders `dist[i][0] = i` (delete everything) and `dist[0][j] = j` (insert everything).

**Why looking only at the last letters is enough.** In some best edit script, consider what happens to the last
letter of each word: either the two are matched with each other (equal, or by a replacement), or the last letter
of the first word is deleted, or the last letter of the second was inserted. These three cases are exhaustive,
and each leaves a smaller instance of the same problem that must itself be solved optimally.

**The grid picture.** Each cell `(i, j)` is a point; moving diagonally consumes a letter of both words (free if
they agree, cost 1 otherwise), moving down deletes, moving right inserts. The edit distance is a **shortest path**
from the top-left to the bottom-right corner. Seen this way, problems 62–64 (grid paths) and this one are the
same computation with different step costs, and reading the path back gives the actual edits (a `diff`).

**Uses.** Spell checking, DNA and protein alignment (with other costs it is Needleman-Wunsch), `diff`, fuzzy
search, plagiarism detection.

## Approaches

### 1. Table over prefixes of both words

**Complexity.** Time and space O(m·n) (words up to 500 letters: 250 000 cells).

**Choose it when** asked this question, and when the edits themselves must be reported (walk back through the
table).

<!-- code: dp_table -->

### 2. The same table, one row kept

A row depends on the row above and on its own left part. Keep one array, plus the single "diagonal" value that
the update is about to overwrite.

**Complexity.** Time O(m·n), space O(min(m, n)).

**Choose it when** the words are long and only the number is needed.

<!-- code: dp_one_row -->

## The general form

*Align two sequences with per-step costs:* the same table, different rules.

| Problem | Allowed steps |
|---|---|
| 72 Edit Distance | diagonal (0 or 1), down (1), right (1) |
| 583 Delete Operation for Two Strings | no replacement: diagonal only on equal letters |
| 1143 Longest Common Subsequence | maximise diagonal steps on equal letters |
| 712 Minimum ASCII Delete Sum | deletions cost the character code |
| 161 One Edit Distance | decide "exactly 1" in O(n) without a table |
| 10 / 44 pattern matching | boolean cells |

Identity worth knowing: with insertions and deletions only, `distance = m + n − 2 · LCS`.

## Edge cases

- One or both words empty.
- Equal words (distance 0).
- Words with nothing in common (distance = the longer length).
- A shift (`abcdef` → `bcdefg`): two edits, not six replacements.

## Related problems

- 583 Delete Operation for Two Strings, 1143 Longest Common Subsequence, 161 One Edit Distance,
  10 Regular Expression Matching.
