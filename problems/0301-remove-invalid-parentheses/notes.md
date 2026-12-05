## The task

Remove the **minimum** number of parentheses from a string (which may also contain letters) so that the brackets
become valid. Return all distinct results.

## Background

Two questions are mixed: *how many* brackets must go, and *which* ones (all possibilities).

**How many: one counting pass.** Scan with a counter of open brackets. A `)` arriving when nothing is open can
never be matched: it is surplus. At the end, the openers still open are surplus too. This is the depth counter
of problem 20 / 32 / 921:

```text
")(()("     →   1 surplus ')'  and  2 surplus '('
```

These two numbers are the exact removal budget: fewer removals cannot make the string valid, and removing more
is not allowed.

**Which ones: backtracking with a budget.** Walk the string; at each bracket decide *keep* or *remove*, with
three pieces of state that prune hard:

- `removeOpen`, `removeClose`: removals still allowed of each kind (a removal is possible only while its budget
  lasts);
- `depth`: openers minus closers kept so far (a `)` can be kept only if `depth > 0`).

At the end the string is recorded if both budgets are spent and the depth is 0. Letters are always kept.
Because the budgets are exact, every string recorded has the minimum number of removals.

**Duplicates.** Removing either of two adjacent equal brackets gives the same string (`"(()"` → `"()"` twice).
The simplest cure is to collect results in a **set**. (A finer rule avoids producing duplicates at all: in a run
of equal brackets, only remove a prefix of the run.)

**The other formulation: BFS by number of removals.** Treat strings as states and "remove one bracket" as a move.
Level `k` of a breadth-first search holds all strings obtained with `k` removals; the first level that contains
valid strings gives the answer, and BFS guarantees minimality (as in problem 127). It needs no counting insight,
at the price of generating many invalid strings and holding whole levels in memory.

## Approaches

### 1. Count the surplus brackets first, then backtrack removing exactly those

**Complexity.** Exponential in the worst case; the budgets and the depth test cut most branches. Extra space
O(n).

**Choose it when** asked this question.

<!-- code: dfs_counted_removals -->

### 2. Breadth-first search by number of removals; stop at the first level with valid strings

**Complexity.** Up to C(n, k) strings on level `k`, each checked in O(n).

**Choose it when** you want the version that is obviously minimal; fine for the input limit (25 characters with
at most 20 brackets), heavier than approach 1.

<!-- code: bfs_levels -->

## The general form

*Make a bracket string valid with the fewest edits:*

| Problem | Asked for | Tool |
|---|---|---|
| 921 Minimum Add to Make Parentheses Valid | the number | the counting pass alone |
| 1249 Minimum Remove to Make Valid Parentheses | one result | counting pass + mark the surplus brackets |
| 301 Remove Invalid Parentheses | all results | counting pass + backtracking, or BFS |
| 32 Longest Valid Parentheses | longest valid part | stack of indices |
| 678 Valid Parenthesis String | wildcards | a range of possible depths |

## Edge cases

- Already valid (the string itself is the only result).
- Nothing valid can remain (the result is the empty string, as one entry).
- Letters only.
- Several removals that lead to the same string.
- Surplus closers at the start and surplus openers at the end together.

## Related problems

- 20 Valid Parentheses, 22 Generate Parentheses, 921 Minimum Add to Make Parentheses Valid, 1249 Minimum Remove
  to Make Valid Parentheses.
