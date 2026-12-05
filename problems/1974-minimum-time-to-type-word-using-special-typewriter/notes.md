## The task

Letters `a`–`z` sit on a circle with a pointer starting at `a`. Each second you move the pointer one step either
way, or type the letter under it. Return the fewest seconds to type `word`.

## Background

**Each move is independent: go the shorter way round.** The distance between two letters on the circle is
`min(d, 26 − d)`. Add 1 second per letter for typing.

## Approaches

### 1. Move the pointer the shorter way around the 26-letter circle to each next letter, plus one second to type it

**Complexity.** O(n).

<!-- code: circle_distance -->

## The general form

*Distances on a circle: `min(d, size − d)`.*

- 1974 Minimum Time to Type Word Using Special Typewriter.
- 1652 Defuse the Bomb.

## Edge cases

- Repeated letters (0 moves).

## Related problems

- 1652.
