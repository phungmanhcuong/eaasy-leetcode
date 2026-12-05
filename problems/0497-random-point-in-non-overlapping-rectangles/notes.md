## The task

Given non-overlapping axis-aligned rectangles `[x1, y1, x2, y2]`, implement `pick()`, which returns an **integer
point** chosen uniformly at random among all integer points covered by the rectangles (borders included).

## Background

**Uniform over points, not over rectangles.** Choosing a rectangle uniformly and then a point inside it
over-represents the points of small rectangles. Each rectangle must be chosen with probability proportional to
**the number of integer points it contains**:

```text
points = (x2 − x1 + 1) · (y2 − y1 + 1)          (the "+ 1": both borders are included)
```

Using the area `(x2 − x1)·(y2 − y1)` is the usual mistake; a degenerate rectangle (a segment or a single point)
has area 0 and still contains points.

**Number all points and pick one index.** Conceptually, line up all integer points: first those of rectangle 0,
then rectangle 1, … Pick a uniform index in `0 … total − 1`:

- the **rectangle** is found from the prefix sums of the point counts, by binary search (the first prefix that
  exceeds the index): this is exactly problem 528 (Random Pick with Weight);
- the **position inside the rectangle** is the leftover offset, decoded with division and remainder by the
  rectangle's width (the row-major mapping of problem 566): no second random number is needed.

Preprocessing O(n), each pick O(log n).

**Without preprocessing: weighted reservoir sampling.** Scan the rectangles keeping one candidate; a rectangle
with `p` points replaces the candidate with probability `p / (points seen so far)`. By the telescoping argument
of problem 382, each rectangle ends up chosen with probability `p / total`. O(n) per pick, O(1) memory.

**Sizes.** Coordinates reach ±10⁹ in the statement's general form, and the total number of points can exceed 32
bits: use 64-bit counts.

## Approaches

### 1. Prefix sums of the number of integer points per rectangle; binary search a random point index

**Complexity.** O(n) to build, O(log n) per pick, O(n) memory.

**Choose it when** asked this question.

<!-- code: prefix_counts_binary_search -->

### 2. Weighted reservoir sampling over the rectangles on every pick

**Complexity.** O(n) per pick, O(1) extra memory.

**Choose it when** the rectangles arrive as a stream or memory is the constraint.

<!-- code: reservoir_over_rectangles -->

## The general form

See the selection table in [problem 398](../0398-random-pick-index/README.md). *Sample uniformly from a union
of groups: pick the group by its size, then an element inside it.*

- 497 Random Point in Non-overlapping Rectangles (groups = rectangles, size = lattice points).
- 528 Random Pick with Weight (the group selection alone).
- 478 Generate Random Point in a Circle (continuous; by area).
- 710 Random Pick with Blacklist (a range with holes).
- 519 Random Flip Matrix (without replacement).

## Edge cases

- A rectangle that is a single point or a segment (it has points although its area is 0).
- Rectangles of very different sizes.
- Negative coordinates.
- Totals beyond 32 bits.

## Related problems

- 528 Random Pick with Weight, 478 Generate Random Point in a Circle, 382 Linked List Random Node, 304.
