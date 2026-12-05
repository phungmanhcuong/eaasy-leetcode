## The task

A rule replaces a block of letters with its replacement, if its pattern matches there (`*` matches anything). It costs its base cost plus one per `*`.
A position can be used by only one rule. Return the cheapest way to turn `source` into `target`, or −1.

## Background

**No overlaps, so the original letters decide.** Each position is changed at most once, so every rule reads the original `source` letters. The final
string is a series of pieces: single letters left as they are (they must already match `target`) and blocks fixed by one rule each.

**DP over positions.** `best[i]` = cheapest way to make the first `i` letters right. From `i`:

- keep letter `i` if `source[i] == target[i]`;
- or use a rule starting at `i` whose pattern fits `source` there and whose replacement equals `target` there.

## Approaches

### 1. Rules work on positions that were never touched, so each rule acts on the original letters and the pieces do not overlap; best[i] = cheapest way to fix the first i letters: keep letter i if it already matches, or apply a rule that starts at i, whose pattern fits source there and whose replacement equals target there

**Complexity.** O(n · R · L), with `R` rules of length at most `L`.

<!-- code: segment_dp -->

## The general form

*Cover a string with non-overlapping pieces from a menu: DP over the position where the next piece starts.*

- 3995 Minimum Cost to Convert String III.
- 2977 Minimum Cost to Convert String II.

## Edge cases

- Already equal (0).
- A letter that differs and no rule can fix it (−1).

## Related problems

- 2976, 2977.
