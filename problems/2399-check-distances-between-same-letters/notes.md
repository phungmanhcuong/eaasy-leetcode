## The task

Every letter in `s` appears exactly twice. Check that, for each letter, the number of letters between its two copies equals
`distance[letter]`.

## Background

**Remember the first position of each letter.** At the second copy, the letters in between number `i − first − 1`.

## Approaches

### 1. Remember where each letter first appears; at its second copy, check that the number of letters between them equals distance[letter]

**Complexity.** O(n).

<!-- code: first_seen -->

## The general form

*Distances between repeats: remember the first index of each value.*

- 2399 Check Distances Between Same Letters.
- 1624 Largest Substring Between Two Equal Characters.

## Edge cases

- Two copies next to each other (distance 0).

## Related problems

- 1624.
