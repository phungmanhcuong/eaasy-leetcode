## The task

A rectangular cake of height `h` and width `w` is cut along some horizontal lines and some vertical lines.
Return the area of the biggest piece, modulo 10⁹ + 7.

## Background

**Height and width are independent.** Each piece's height is a gap between two neighbouring horizontal cuts
(or the cake's edge), and its width is a gap between vertical cuts. Every height can be combined with every
width. So the biggest piece = (biggest height gap) × (biggest width gap).

**Find the biggest gap.** Sort the cuts and look at neighbours; don't forget the gaps from the edges (0 and
`h`, or 0 and `w`) to the first and last cut.

**Use 64-bit numbers** for the product: it can reach 10¹⁸ before the modulus.

## Approaches

### 1. Sort the cuts; the biggest piece uses the biggest gap between horizontal cuts and the biggest gap between vertical cuts (edges included)

**Complexity.** O(h log h + v log v) for the sorts.

<!-- code: largest_gaps -->

## The general form

*A grid cut in two directions: handle each direction on its own.*

- 1465 Maximum Area of a Piece of Cake After Horizontal and Vertical Cuts.
- 164 Maximum Gap.

## Edge cases

- The biggest gap touching an edge of the cake.
- Huge sizes (the modulus and 64-bit numbers).

## Related problems

- 164.
