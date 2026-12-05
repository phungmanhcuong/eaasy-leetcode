## The task

Count the nodes whose value equals the average of all values in their subtree (rounded down).

## Background

**Children first.** A subtree's sum and size come from its children's sums and sizes plus the node itself. Return both
from each call, and compare the average at every node.

## Approaches

### 1. Each node returns the sum and the number of nodes in its subtree (children first); a node counts if its value equals sum / count, rounded down

**Complexity.** O(n).

<!-- code: sum_and_count -->

## The general form

*Subtree totals: a post-order walk returning (sum, count).*

- 2265 Count Nodes Equal to Average of Subtree.
- 1120 Maximum Average Subtree.

## Edge cases

- One node (always counts).

## Related problems

- 1120.
