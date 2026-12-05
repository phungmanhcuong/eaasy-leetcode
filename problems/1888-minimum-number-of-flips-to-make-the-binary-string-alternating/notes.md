## The task

Two operations on a binary string: move the first character to the end (free, any number of times), and flip a
character (counts). Return the fewest flips to make the string alternating.

## Background

**Rotations are windows of the doubled string.** Every rotation of `s` appears as a window of length `n` in
`s + s`. So slide a window of length `n` over it.

**Count mismatches against one pattern.** Compare with `0101…` aligned to the doubled string; for a window, the
other pattern `1010…` needs exactly `n − mismatches` flips. (For odd `n` the alignment shifts between rotations,
which the two patterns together handle.) Keep the mismatch count up to date as the window slides.

## Approaches

### 1. Rotations are windows of length n in s + s; slide such a window, counting mismatches against 0101... (the other pattern needs n minus that); take the best

**Complexity.** O(n) time.

<!-- code: doubled_window -->

## The general form

*All rotations of a string: windows of length n in s + s.*

- 1888 Minimum Number of Flips to Make the Binary String Alternating.
- 1758 Minimum Changes To Make Alternating Binary String.
- 796 Rotate String.

## Edge cases

- Odd length (rotation can line up the ends).
- Already alternating (0).

## Related problems

- 1758, 796.
