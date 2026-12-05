## The task

A string has only `a`, `b` and `c`. Each minute you take the leftmost or the rightmost letter. Return the fewest minutes to
have at least `k` of each letter, or −1.

## Background

**Think about what you leave behind.** Taking from both ends always leaves one middle stretch untouched. Fewest minutes
means the **longest** middle stretch, as long as the letters outside it still include `k` of each.

**Sliding window.** Grow the middle on the right. Whenever that leaves fewer than `k` of some letter outside, shrink it from
the left. Keep the longest valid middle.

## Approaches

### 1. Taking from both ends leaves a middle part untouched; make that middle as long as possible while the letters outside it still hold k of each, with a sliding window

**Complexity.** O(n).

<!-- code: longest_middle -->

## The general form

See [problem 1658](../1658-minimum-operations-to-reduce-x-to-zero/README.md): "take from both ends" = keep the best
middle window.

- 2516 Take K of Each Character From Left and Right.
- 1658 Minimum Operations to Reduce X to Zero.

## Edge cases

- Not enough letters in total (−1).
- `k = 0` (0 minutes).

## Related problems

- 1658.
