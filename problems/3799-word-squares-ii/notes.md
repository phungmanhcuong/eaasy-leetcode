## The task

From a list of different 4-letter words, pick four different words as the top row, left column, right column and bottom row of a square frame, so
that the letters meet at the four corners. Return every such square, sorted.

## Background

**Few words.** At most 15, so there are at most `15 · 14 · 13 · 12` ordered choices. Check the four corner letters of each and sort the results.

## Approaches

### 1. There are at most 15 words, so try every ordered choice of 4 different words as top, left, right and bottom, keep those whose four corners match, and sort them

**Complexity.** O(n⁴).

<!-- code: try_all_orders -->

## The general form

*Small inputs with a few slots: try every assignment.*

- 3799 Word Squares II.
- 425 Word Squares (paid; not in this repo).

## Edge cases

- No square (empty list).

## Related problems

- 79.
