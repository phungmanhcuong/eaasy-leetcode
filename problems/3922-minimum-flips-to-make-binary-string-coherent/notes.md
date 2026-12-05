## The task

A binary string is *coherent* if it has no `0, 1, 1` and no `1, 1, 0` as a subsequence (letters in that order, not necessarily next to each other).
Return the fewest flips that make it coherent.

## Background

**Which strings are coherent?** Count the `1`s.

- **At most one `1`:** no pattern needs two `1`s, so it is fine.
- **Two or more `1`s:** no `0` may come before the second-to-last `1`, and no `0` may come after the second `1`.
  - With exactly two `1`s, every `0` must sit between them, so the string is `1 0…0 1`.
  - With three or more, those two rules leave no room for any `0`, so the string is all `1`s.

So there are three target shapes, and the answer is the cheapest of:

- keep at most one `1`: flip all but one `1` (`ones − 1`, or 0);
- all `1`s: flip every `0`;
- `1`, then `0`s, then `1`: fix the two ends and flip every `1` in the middle.

## Approaches

### 1. A coherent string has at most one 1, or only 1s, or a 1 at both ends with only 0s between; compute the flips for each shape and take the smallest

**Complexity.** O(n).

<!-- code: three_shapes -->

## The general form

*"Avoid these patterns": first list every string that avoids them, then pay the cheapest way to reach one.*

- 3922 Minimum Flips to Make Binary String Coherent.
- 926 Flip String to Monotone Increasing.

## Edge cases

- One character (always coherent).

## Related problems

- 926.
