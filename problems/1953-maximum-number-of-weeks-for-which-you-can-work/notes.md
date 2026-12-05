## The task

Each project has some milestones; each week you finish one milestone, and you may never work on the same project
two weeks in a row. Return the most weeks you can work.

## Background

**Only the biggest project can cause trouble.** Its weeks need other work in between. With `rest` milestones in
the other projects, the biggest project can fill at most `rest + 1` weeks.

- If it has at most `rest + 1` milestones, everything can be arranged: `total` weeks.
- Otherwise: `rest` weeks of other work, each followed or preceded by a week of the biggest: `2 · rest + 1`.

(The same idea as [problem 1753](../1753-maximum-score-from-removing-stones/README.md).)

## Approaches

### 1. If the biggest project has at most rest + 1 milestones, every milestone can be done; otherwise only 2 * rest + 1 weeks

**Complexity.** O(n).

<!-- code: biggest_vs_rest -->

## The general form

*No two of the same in a row: limited by the largest group versus everything else.*

- 1953 Maximum Number of Weeks for Which You Can Work.
- 1753 Maximum Score From Removing Stones.
- 767 Reorganize String.

## Edge cases

- One project (1 week).
- Huge totals (64 bits).

## Related problems

- 1753, 767.
