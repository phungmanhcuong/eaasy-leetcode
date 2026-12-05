## The task

Build a triangle of balls: row `i` has `i` balls of one colour, and neighbouring rows have different colours. Return the tallest triangle
you can build with `red` red and `blue` blue balls.

## Background

**Try both starting colours.** With the first colour fixed, the colours of all rows are fixed. Add rows while the needed colour still has
enough balls.

## Approaches

### 1. Rows need 1, 2, 3, ... balls and must alternate colours; try starting with red and with blue, and keep adding rows while the needed colour still has enough balls

**Complexity.** O(√(red + blue)).

<!-- code: try_both_colours -->

## The general form

*Two choices for the start fix everything else: try both.*

- 3200 Maximum Height of a Triangle.
- 441 Arranging Coins.

## Edge cases

- One colour has very few balls.

## Related problems

- 441.
