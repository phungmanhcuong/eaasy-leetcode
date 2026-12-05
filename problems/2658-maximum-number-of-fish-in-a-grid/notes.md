## The task

A grid has land (0) and water cells holding some fish. A fisher starts on a water cell, catches all fish there, and can move
between neighbouring water cells. Return the most fish one fisher can catch.

## Background

**A fisher can clear a whole connected group of water.** So the answer is the largest total of fish in one group.
Flood-fill each group once.

## Approaches

### 1. Every connected group of water cells can be fished completely; flood-fill each group adding up its fish and keep the largest total

**Complexity.** O(m · n).

<!-- code: flood_fill -->

## The general form

See [problem 695](../0695-max-area-of-island/README.md): the best connected region: flood fill with a running total.

- 2658 Maximum Number of Fish in a Grid.
- 695 Max Area of Island.

## Edge cases

- No water (0).

## Related problems

- 695.
