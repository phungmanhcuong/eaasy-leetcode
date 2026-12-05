## The task

One operation picks a letter at index `i` that has the same letter somewhere on its left and somewhere on its right, and deletes the
closest copy on each side. Return the shortest possible length.

## Background

**Each letter on its own.** A letter with at least 3 copies can always lose 2 copies (the middle one picks its neighbours). So it keeps
shrinking by 2 until 1 copy is left (odd count) or 2 copies are left (even count). Letters with fewer than 3 copies stay as they are, which
matches the same rule.

## Approaches

### 1. A letter with c copies can lose two copies at a time while at least 3 remain; so it ends with 1 copy if c is odd and 2 if c is even (c itself if c < 3); add these up

**Complexity.** O(n).

<!-- code: per_letter -->

## The general form

*Operations that remove copies in pairs: the parity of each count decides what is left.*

- 3223 Minimum Length of String After Operations.
- 2716 Minimize String Length.

## Edge cases

- Every letter appears once or twice (nothing changes).

## Related problems

- 2716.
