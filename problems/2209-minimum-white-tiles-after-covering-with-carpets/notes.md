## The task

A floor is a row of black (`0`) and white (`1`) tiles. You have `numCarpets` carpets, each covering `carpetLen` tiles
(they may overlap). Return the fewest white tiles left visible.

## Background

**Decide tile by tile from the left.** At tile `i`, with `j` carpets left:

- leave tile `i` uncovered: pay 1 if it is white, and move to tile `i + 1`;
- start a carpet at tile `i`: it covers `carpetLen` tiles, so jump ahead, with one carpet fewer.

Starting carpets only at uncovered tiles is enough: shifting a carpet to begin at the first tile it must cover never
makes things worse. The table has at most 1,000 × 1,000 entries.

## Approaches

### 1. dp[i][j] = fewest white tiles still showing in floor[i:] with j carpets left: leave tile i (pay 1 if white) or start a carpet at i (skip carpetLen tiles, one carpet fewer)

**Complexity.** O(n · numCarpets).

<!-- code: dp_from_back -->

## The general form

*Cover-or-skip choices along a line: DP over (position, resources left).*

- 2209 Minimum White Tiles After Covering With Carpets.
- 2140 Solving Questions With Brainpower.

## Edge cases

- Enough carpets to cover everything (0).

## Related problems

- 2140.
