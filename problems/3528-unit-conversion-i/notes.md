## The task

Each conversion `[source, target, factor]` says one `source` unit equals `factor` `target` units. Starting from unit 0, every unit can be reached.
For each unit, return how many of it equal one unit 0, modulo 10⁹ + 7.

## Background

**A tree of conversions.** There are `n − 1` conversions and every unit is reachable from unit 0, so they form a tree. Walking down from the root,
each unit's amount is its parent's amount times the factor.

## Approaches

### 1. The conversions form a tree rooted at unit 0; walk it from the root, and each unit's amount is its parent's amount times the conversion factor, modulo 10^9 + 7

**Complexity.** O(n).

<!-- code: multiply_down_the_tree -->

## The general form

*Rates along a tree: multiply down from the root.*

- 3528 Unit Conversion I.
- 399 Evaluate Division.

## Edge cases

- A long chain (the walk uses its own stack).

## Related problems

- 3387, 399.
