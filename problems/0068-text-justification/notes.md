## The task

Format a list of words into lines of exactly `maxWidth` characters. Put as many words on a line as fit; spread
the extra spaces between the words as evenly as possible, giving the left gaps one more when they do not divide
evenly. The last line, and any line with a single word, is left-justified and padded with spaces on the right.

## Background

A **specification-driven simulation**: there is no hidden idea, only rules to implement exactly. It is rated hard
because the rules interact. The way through is to split the job into two independent decisions and settle each
before writing code.

**Decision 1: which words go on the line? (greedy packing)** Words `i … j−1` fit if their letters plus the
minimum spacing fit:

```text
letters + (number of words − 1) <= maxWidth
```

Take words while the *next* one still satisfies this. Greedy is not a heuristic here; the statement demands it
("pack as many words as you can").

**Decision 2: where do the spaces go?** With `letters` characters of words and `gaps = words − 1` gaps:

```text
spaces = maxWidth − letters
each   = spaces / gaps        every gap gets this many
extra  = spaces % gaps        the first `extra` gaps get one more
```

This `divmod` distribution ("as even as possible, remainder to the first ones") is a reusable idiom: splitting a
list into k parts (725), distributing candies, drawing evenly spaced ticks.

**The two exceptions** share one implementation: a line with a single word has no gaps (and would divide by
zero), and the last line must not be stretched. Both are "join with single spaces, pad on the right".

## Approaches

### 1. Pack words greedily, then distribute the spaces

**Complexity.** Every word is looked at once when packing and once when written: O(total characters of the
output). Extra space: one line buffer.

<!-- code: greedy_lines -->

## The general form

*Break a sequence into lines under a width limit, then format each line:*

- 68 Text Justification: greedy breaks, full justification.
- 1592 Rearrange Spaces Between Words: the space-distribution half alone.
- 418 Sentence Screen Fitting: greedy packing repeated on a screen, with cycle shortcuts.
- 725 Split Linked List in Parts: the same `divmod` distribution.
- Real typesetting (TeX) does *not* break lines greedily: it minimises total raggedness with dynamic programming
  over break points (see 1105 Filling Bookcase Shelves for that structure).

## Edge cases

- A line with a single word (no gaps).
- The last line with several words: single spaces, padding at the end.
- Spaces that do not divide evenly: the left gaps are wider.
- A line that fits exactly with single spaces.

## Related problems

- 1592 Rearrange Spaces Between Words, 418 Sentence Screen Fitting, 725 Split Linked List in Parts.
