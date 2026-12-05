## The task

Two letters are *almost equal* if they are the same or next to each other in the alphabet (like `a` and `b`). Change as few letters
as possible so that no two neighbours are almost equal.

## Background

**Fix pairs from the left.** When `word[i − 1]` and `word[i]` are almost equal, change `word[i]` to a letter far from both of its
neighbours (there are 26 letters, so one always exists). That one change fixes both the pair before it and the pair after it, so we
can skip the next pair.

## Approaches

### 1. Walk left to right; when two neighbours are almost equal, change the second one (to a letter far from both sides) and skip past it, since that change also fixes the next pair

**Complexity.** O(n).

<!-- code: change_second -->

## The general form

*Fix bad neighbour pairs: change the right one of the pair, which also fixes the next pair.*

- 2957 Remove Adjacent Almost-Equal Characters.
- 1578 Minimum Time to Make Rope Colorful.

## Edge cases

- One letter (0).

## Related problems

- 1578.
