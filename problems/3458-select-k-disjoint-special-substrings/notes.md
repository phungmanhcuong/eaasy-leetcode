## The task

A *special* substring is not the whole string, and every letter in it appears nowhere outside it. Can you pick `k` special substrings that do not
overlap?

## Background

**Special substrings hold whole letters.** If a letter is inside, all its copies are inside. Start at the first copy of some letter and stretch the
end until every letter met has all its copies inside. If some letter met has a copy *before* the start, no special substring starts here. This
gives at most 26 shortest candidates, and any special substring contains one of them.

**Pick as many as possible.** Classic interval scheduling: sort by end and take each one that starts after the last one taken ends.

## Approaches

### 1. A special substring must hold all copies of every letter in it, so the shortest ones start at a letter's first copy and stretch to cover every letter they meet; build those (at most 26), drop the whole string, and count how many fit without overlapping by taking the earliest ends first

**Complexity.** O(26 · n).

<!-- code: closed_intervals -->

## The general form

*Pieces that must contain all copies of their letters: build each letter's closed interval, then interval scheduling.*

- 3458 Select K Disjoint Special Substrings.
- 763 Partition Labels.

## Edge cases

- `k = 0` (always true).
- The only candidate is the whole string.

## Related problems

- 763, 1520.
