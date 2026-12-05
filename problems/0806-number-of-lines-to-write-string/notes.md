## The task

Each letter has a width in pixels and a line holds at most 100 pixels. Write the string letter by letter,
moving to a new line when the next letter does not fit. Return the number of lines used and the width of the
last line.

## Background

**Greedy line filling.** Keep the width used on the current line. For each letter: if adding it would exceed
100, start a new line with this letter; otherwise add it. Nothing is ever reconsidered, because the rule of the
problem is itself greedy.

**Details.**

- The test is `width + w > 100`: a line of exactly 100 is full but valid.
- The count starts at **1** line (the string is non-empty).
- A letter always fits on an empty line (widths are at most 10).

This is the simplest form of **text wrapping**. With words instead of letters it is the first half of problem
68 (Text Justification); minimising raggedness instead of filling greedily is a DP (word wrap, 1105-style),
and counting how often a sentence fits on a screen is 418.

## Approaches

### 1. Write letter by letter, starting a new line when the next letter would exceed 100

**Complexity.** O(n) time, O(1) space.

<!-- code: simulate_lines -->

## The general form

*Fill fixed-capacity containers greedily in order:*

- 806 Number of Lines To Write String.
- 68 Text Justification (words; then distribute spaces).
- 418 Sentence Screen Fitting.
- 1011 Capacity To Ship Packages Within D Days (the same filling as a feasibility test inside a binary
  search).
- 2024-style segment problems.

## Edge cases

- A line filled to exactly 100 pixels.
- One letter more than a full line.
- A single letter.

## Related problems

- 68 Text Justification, 418 Sentence Screen Fitting, 1011.
