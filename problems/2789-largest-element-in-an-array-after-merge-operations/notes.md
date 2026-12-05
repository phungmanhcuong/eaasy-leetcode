## The task

If `nums[i] ≤ nums[i + 1]`, you may replace both with their sum. Return the largest number you can end up with.

## Background

**Build from the right.** A number can be merged into what is on its right only if it is not bigger. Growing the right
part as much as possible makes later merges easier. So walk from the right with a running total: merge when allowed,
otherwise start a new total. Keep the largest total.

## Approaches

### 1. Walk from the right, keeping the current merged value; a number not bigger than it is merged into it; a bigger one starts a new value; return the largest value seen

**Complexity.** O(n).

<!-- code: merge_from_right -->

## The general form

*Merges that need "left ≤ right": greedy from the right so the right side grows first.*

- 2789 Largest Element in an Array after Merge Operations.
- 2366 Minimum Replacements to Sort the Array.

## Edge cases

- A first number bigger than everything after it.

## Related problems

- 2366.
