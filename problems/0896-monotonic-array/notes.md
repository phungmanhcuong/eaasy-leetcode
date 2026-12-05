## The task

Decide whether an array is **monotonic**: entirely non-decreasing or entirely non-increasing.

## Background

**An array fails to be monotonic exactly when it both rises and falls somewhere.** One pass with two flags:
note whether any adjacent pair goes up and whether any goes down; equal neighbours set neither. The array is
monotonic unless both flags are set.

No need to decide the direction in advance, and no need for two passes ("is it non-decreasing?" or "is it
non-increasing?").

**Fixing the direction from the ends.** A non-decreasing array has `first ≤ last`, a non-increasing one
`first ≥ last`. So the ends determine the only direction worth checking; then every step must agree with it.
(If the ends are equal, a monotonic array must be constant, and the check for "non-decreasing" detects any
deviation, because a deviation upwards must be followed by a step down.)

**Equal neighbours are allowed** in both directions: the comparisons that count as violations are strict.

Scanning adjacent pairs with a little state is the pattern of 665 (at most one violation), 941 (mountain), 376
(wiggle), 1752 (sorted and rotated).

## Approaches

### 1. Track whether a rise and whether a fall has been seen

**Complexity.** O(n) time, O(1) space.

<!-- code: two_flags -->

### 2. Take the direction from the two ends, then check every step against it

**Complexity.** O(n) time, O(1) space.

<!-- code: compare_with_direction -->

## The general form

*Classify a sequence by the signs of its adjacent differences:*

- 896 Monotonic Array (never both signs).
- 665 Non-decreasing Array (one repair allowed).
- 941 Valid Mountain Array (up, then down).
- 376 Wiggle Subsequence (alternating signs).
- 1752 Check if Array Is Sorted and Rotated (at most one descent, cyclically).

## Edge cases

- One element; all elements equal (monotonic in both senses).
- Equal ends with a different value between them.
- A change of direction after a plateau.

## Related problems

- 665 Non-decreasing Array, 941 Valid Mountain Array, 1752.
