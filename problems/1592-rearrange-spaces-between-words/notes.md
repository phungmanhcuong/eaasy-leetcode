## The task

Rearrange the spaces in a text so that every gap between neighbouring words has the same, largest possible
number of spaces. Any spaces left over go at the end. The length stays the same.

## Background

**Count, divide, join.** With `S` spaces and `W` words there are `W − 1` gaps. Each gap gets `S / (W − 1)`
spaces (rounded down), and the remainder goes at the end. With a single word, every space goes at the end.

## Approaches

### 1. Count spaces and words; put spaces / (words - 1) between each pair of words and the rest at the end

**Complexity.** O(n).

<!-- code: spread_spaces -->

## The general form

*Spread items evenly over gaps: divide, and put the remainder at the end.*

- 1592 Rearrange Spaces Between Words.
- 68 Text Justification.

## Edge cases

- One word (all spaces at the end).
- Spaces before the first word.

## Related problems

- 68.
