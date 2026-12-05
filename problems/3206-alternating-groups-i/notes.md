## The task

Tiles form a circle. A group of 3 neighbouring tiles is *alternating* if the middle tile has a different colour from both its neighbours.
Count the alternating groups.

## Background

**Every tile is the middle of exactly one group of 3.** Check each tile against its two neighbours, wrapping around the circle.

## Approaches

### 1. Every tile is the middle of one group of 3 (the circle wraps around); count the middles that differ from both neighbours

**Complexity.** O(n).

<!-- code: check_each_middle -->

## The general form

*Circular arrays: use `% n` for neighbours.*

- 3206 Alternating Groups I.
- 3208 Alternating Groups II.

## Edge cases

- All one colour (0).

## Related problems

- 3208.
