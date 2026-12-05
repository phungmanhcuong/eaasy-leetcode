## The task

Same setup as [problem 3372](../3372-maximize-the-number-of-target-nodes-after-connecting-trees-i/README.md), but now a node is a *target* if its
distance is **even**.

## Background

**Even distance = same colour.** Colour a tree in two colours so that neighbours differ. Two nodes are an even distance apart exactly when they
have the same colour.

**Adding it up.** In tree 1, node `i`'s targets are the nodes of its own colour. In tree 2, the new edge decides which colour ends up at an even
distance, and we can choose: take the bigger colour group.

## Approaches

### 1. In a tree, two nodes are an even distance apart exactly when they have the same colour in a two-colouring; for node i, count its colour in tree 1, and from tree 2 take the bigger colour group (the new edge flips the parity)

**Complexity.** O(n + m).

<!-- code: parity_colours -->

## The general form

*Even or odd distances in a tree: two-colour it.*

- 3373 Maximize the Number of Target Nodes After Connecting Trees II.
- 785 Is Graph Bipartite?.

## Edge cases

- A star-shaped tree.

## Related problems

- 3372, 785.
