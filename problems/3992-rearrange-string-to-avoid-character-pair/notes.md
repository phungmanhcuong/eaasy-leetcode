## The task

Rearrange the letters of `s` so that every `y` comes before every `x`. Return any such arrangement.

## Background

**Put the y's first and the x's last.** The other letters can go anywhere, for example in the middle. Many answers are correct, so the tests check the
rule instead of comparing with one string.

## Approaches

### 1. Write every y first, then the other letters, then every x; any order of the other letters is fine

**Complexity.** O(n).

<!-- code: y_first_x_last -->

## The general form

*Ordering constraints between groups: write the groups in a valid order.*

- 3992 Rearrange String to Avoid Character Pair.
- 791 Custom Sort String.

## Edge cases

- `x` or `y` not in `s` (keep the letters as they are).

## Related problems

- 791.
