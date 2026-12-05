## The task

Vertical walls of given heights stand at positions 0, 1, 2, …. Pick two walls; together with the ground they hold
water up to the height of the shorter one. Return the largest amount: `min(h[i], h[j]) × (j − i)`.

## Background

**Two pointers from both ends as a proof of elimination.** There are n(n−1)/2 pairs. The two-pointer method looks
at only n − 1 of them, and is correct because every step *proves* that a whole group of pairs cannot win, then
discards the group.

Start with the widest pair. Say the left wall is the shorter one. Every other container that uses this left wall
is narrower, and its water level is still limited by this same wall, so it holds **less or equal**. All pairs with
this wall are settled at once: drop the wall and move inwards.

This style of argument (*"the current candidate is the best this element will ever be part of, so remove the
element"*) is the core of most opposite-ends two-pointer solutions and of many greedy algorithms. When you cannot
state such an argument, the two-pointer idea probably does not apply.

## Approaches

### 1. Two pointers, move the shorter wall

Keep the best area seen. At each step compute the area of the current pair, then move the pointer at the shorter
wall. With equal walls either may move (both are finished: any narrower container with one of them is limited to
the same height).

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Brute force, every pair

**Complexity.** Time O(n²). With n up to 10⁵ this is 5·10⁹ pairs, too slow for the judge; it is kept as the
reference version for random-input comparison.

<!-- code: brute_force -->

## The general form

*Optimise `f(i, j)` over pairs `i < j` when moving one end can be proven useless:*

- **Sorted pair sums (167, 15):** a sum too small rules out the left value.
- **Container (this one):** the shorter wall is ruled out.
- **Trapping Rain Water (42):** the side with the lower running maximum can be settled now.
- **Squares of a sorted array (977), merging from the ends (88):** the largest remaining value is at one of the
  two ends.

Do not confuse this problem with 42: here the walls between the chosen two do not exist for the water; there every
wall displaces water.

## Edge cases

- Two walls only.
- Walls of height 0.
- Equal heights at both pointers.
- A tall, narrow pair that beats the widest pair.

## Related problems

- 42 Trapping Rain Water, 84 Largest Rectangle in Histogram, 167 Two Sum II.
