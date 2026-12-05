## The task

Repeatedly cut off the longest prefix of `s` that has at most `k` different letters; each cut makes one piece. Before you start, you
may change **at most one** letter. Return the most pieces.

## Background

**Without the change,** the cutting is greedy and fixed.

**Prepare both sides.** Cut greedily from the left and remember, before each position `i`, the finished pieces and the letters of the
open piece. Do the same from the right for the part after `i`. (Cutting from the right gives the same number of pieces for the right part.)

**Changing `s[i]`.** Let `L` be the letters of the left open piece and `R` those of the right open piece. Three cases:

- **+3 pieces:** both `L` and `R` already have `k` letters, and some letter is in neither. Then that letter cannot join either piece, so
  it stands alone between them.
- **+1 piece:** `L` and `R` together have fewer than `k` letters. Whatever we choose, everything around `i` stays in one piece.
- **+2 pieces:** in every other case, we can pick a letter that forces exactly one cut.

Try every `i` and keep the best, together with "no change".

**Checked against brute force.** Trying all 26 letters at every position on thousands of random short strings gives the same answers.

## Approaches

### 1. Cut greedily from the left and from the right, remembering at each position the number of finished pieces and the letters of the open piece; changing s[i] then joins the two sides in one of three ways (+1, +2 or +3 pieces), decided by how many letters each open piece has

**Complexity.** O(n) (each bit count is on a 26-bit mask).

<!-- code: left_right_greedy -->

## The general form

*"Change one item, then run a greedy": precompute the greedy from both sides, then join them at the changed item.*

- 3003 Maximize the Number of Partitions After Operations.
- 1888 Minimum Number of Flips to Make the Binary String Alternating.

## Edge cases

- `k = 26` (always one piece).

## Related problems

- 1888.
