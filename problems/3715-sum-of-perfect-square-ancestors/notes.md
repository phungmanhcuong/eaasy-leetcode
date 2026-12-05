## The task

In a tree rooted at node 0, for each node count its ancestors `a` with `nums[node] · nums[a]` a perfect square. Return the total over all nodes.

## Background

**When is a product a perfect square?** Every prime must appear an even number of times. Remove square factors from each number to get its
*square-free part* (the product of primes with an odd power). Two numbers multiply to a square exactly when their square-free parts are equal.

**Counting ancestors.** Walk the tree keeping a count of the square-free parts on the root path. At each node, add the count of its own part, then
add it to the counts for its children, and remove it when leaving.

## Approaches

### 1. Two numbers multiply to a perfect square exactly when they have the same square-free part (the product of primes appearing an odd number of times); walk the tree keeping counts of square-free parts on the root path, and add the count matching each node's part

**Complexity.** O(V log log V + n log V).

<!-- code: kernel_counts_on_path -->

## The general form

*"Product is a perfect square": compare square-free parts. Ancestor questions: counts on the root path during DFS.*

- 3715 Sum of Perfect Square Ancestors.
- 2862 Maximum Element-Sum of a Complete Subset of Indices.

## Edge cases

- The value 1 (square-free part 1).

## Related problems

- 2862.
