## The task

Same as [problem 3291](../3291-minimum-number-of-valid-strings-to-form-target-i/README.md), but the target and words are much longer.

## Background

**Only the longest piece matters.** If a word prefix of length `L` starts at position `i`, every shorter prefix also starts there. So from `i`
we can jump to any spot up to `i + L`.

**Find `L` for every position.** For each word, a Z-function on `word + "#" + target` gives, at every target position, how long the word's
prefix matches there. Keep the longest over all words.

**Then it is Jump Game II.** Walk the target. Track how far the current number of pieces reaches, and how far one more piece could reach. When
we hit the end of what is covered, take one more piece.

## Approaches

### 1. For each position, find the longest word prefix that starts there (a Z-function per word); any shorter piece is also valid, so from i you can reach any spot up to i + that length; then it is Jump Game II: count the fewest jumps greedily

**Complexity.** O(w · (n + L)) for `w` words.

<!-- code: z_then_jumps -->

## The general form

*"Fewest pieces, where any shorter piece is also allowed": find the longest reach from each spot, then Jump Game II.*

- 3292 Minimum Number of Valid Strings to Form Target II.
- 45 Jump Game II.

## Edge cases

- A position where nothing starts (−1).

## Related problems

- 3291, 45.
