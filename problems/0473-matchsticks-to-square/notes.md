## The task

Given matchsticks of various lengths (at most 15), decide whether **all** of them can be used, unbroken, to form
a square: four groups with equal sums.

## Background

A special case of *partition into k equal-sum subsets* (problem 698, k = 4): NP-hard in general, small enough
here for exhaustive search with good pruning or a DP over subsets.

**Cheap rejections first.** The total must be divisible by 4; there must be at least four sticks; no stick may
be longer than a side.

**Backtracking into four bins.** Take the sticks one by one and try each of the four sides that still has
room. Unpruned this is 4¹⁵ ≈ 10⁹ assignments; three standard cuts make it instant:

1. **Longest sticks first.** Large items have few places to go, so wrong decisions are detected near the root
   of the search tree instead of deep inside it.
2. **Never overfill:** a side's sum may not exceed the target.
3. **Skip symmetric choices.** Putting a stick on side 2 when side 1 has the *same current length* leads to an
   identical sub-problem. Trying only one side of each distinct length removes the factor of up to 4! caused by
   permuting the sides.

Because the total is exactly four sides, placing all sticks without overfilling means every side is exactly
full: no final check is needed.

**Bitmask DP.** Think of filling the sides **one after another**. A state is the **set of sticks used so far**;
the amount on the side currently being filled is determined by the set (`sum of the set mod side`). Record, for
each reachable set, that amount; from a set, any unused stick that still fits may be added, and a side that
becomes full wraps around to 0. The square exists when the full set is reachable. 2¹⁵ = 32 768 states with 15
transitions each, and no worst-case blow-up.

The two methods are the standard pair for small NP-hard assignment problems: **backtracking with pruning**
(fast when the instance is easy, exponential in bad cases) and **DP over subsets** (a guaranteed 2ⁿ·n).

## Approaches

### 1. Backtracking: put each stick (longest first) on one of the four sides

**Complexity.** O(4ⁿ) in the worst case; the three prunings make it fast in practice.

**Choose it when** asked this question.

<!-- code: backtracking_sides -->

### 2. Bitmask DP: fill the sides one after the other; a state is the set of used sticks

**Complexity.** O(2ⁿ · n) time, O(2ⁿ) memory.

**Choose it when** a guaranteed bound is wanted.

<!-- code: bitmask_dp -->

## The general form

See the bitmask table in [problem 464](../0464-can-i-win/README.md). *Distribute items into groups with equal
(or bounded) sums:*

- 473 Matchsticks to Square (4 groups), 698 Partition to K Equal Sum Subsets (k groups).
- 416 Partition Equal Subset Sum (2 groups: plain subset-sum DP suffices).
- 1723 Find Minimum Time to Finish All Jobs, 2305 Fair Distribution of Cookies (minimise the largest group).
- 1986 Minimum Number of Work Sessions (bin packing with a capacity).

## Edge cases

- A total not divisible by 4.
- A stick longer than the side.
- Fewer than four sticks.
- A divisible total with no valid grouping.
- Instances where a greedy grouping fails and backtracking is needed.

## Related problems

- 698 Partition to K Equal Sum Subsets, 416 Partition Equal Subset Sum, 1723, 2305 Fair Distribution of Cookies.
