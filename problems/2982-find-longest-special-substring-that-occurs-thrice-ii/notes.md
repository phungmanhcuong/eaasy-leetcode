## The task

Same as [problem 2981](../2981-find-longest-special-substring-that-occurs-thrice-i/README.md), but with up to 5 · 10⁵ letters: return
the length of the longest one-letter substring that appears at least 3 times, or −1.

## Background

**Only runs matter.** A one-letter substring sits inside a run of that letter. For each letter, only its 3 longest runs matter. Call
their lengths `a ≥ b ≥ c` (0 if missing).

**Three ways to fit three copies of length L:**

- all three inside the longest run: a run of length `a` holds `a − L + 1` copies, so `L = a − 2`;
- two inside the longest run, one inside the second: `L = min(a − 1, b)`;
- one in each of the three runs: `L = c`.

Take the best over all letters. If it is 0, the answer is −1.

## Approaches

### 1. For each letter keep its 3 longest runs a >= b >= c; three copies of length L fit as: three inside the longest run (a - 2), two in it and one in the second (min(a - 1, b)), or one in each (c); take the best over all letters

**Complexity.** O(n).

<!-- code: best_three_runs -->

## The general form

*Repeated one-letter substrings: think in runs, and keep only the few longest runs per letter.*

- 2982 Find Longest Special Substring That Occurs Thrice II.
- 2981 Find Longest Special Substring That Occurs Thrice I.

## Edge cases

- No letter appears 3 times (−1).

## Related problems

- 2981.
