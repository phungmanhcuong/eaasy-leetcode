## The task

Same as [problem 3713](../3713-longest-balanced-substring-i/README.md), but the string only uses `a`, `b` and `c`, and it can have 10⁵ characters.

## Background

**Split by how many letters the substring uses.**

- One letter: any run of equal letters is balanced; take the longest run.
- Two letters, say `a` and `b`: the substring must avoid `c`, so work inside each stretch without `c`. Equal counts of `a` and `b` mean the running
  difference `count(a) − count(b)` is the same at both ends. Remember the first index of each difference.
- All three: equal counts mean the pair (`a − b`, `b − c`) is the same at both ends. Same trick with pairs.

## Approaches

### 1. With only a, b and c, a balanced substring uses one, two or three letters: one letter is the longest run; for two letters, inside stretches without the third letter, equal counts mean the same prefix difference; for all three, the same pair of prefix differences; the first index of each difference gives the longest stretch

**Complexity.** O(n).

<!-- code: one_two_three_letters -->

## The general form

*Longest substring with equal counts: the same prefix differences at both ends, remembered by first index.*

- 3714 Longest Balanced Substring II.
- 525 Contiguous Array.

## Edge cases

- Only one letter.

## Related problems

- 3713, 525.
