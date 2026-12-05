## The task

As in problem 198, adjacent houses cannot both be robbed, but now the houses stand in a **circle**: the first
and the last are neighbours too. Return the largest amount that can be taken.

## Background

**Break the circle with a case split.** The row DP of
[problem 198](../0198-house-robber/README.md) needs a beginning: a first house with no predecessor. A circle
has none. The standard cure for a circular constraint is to **fix the status of one element** and solve what
remains as a line.

The first and last house are adjacent, so they are never both robbed. Therefore every valid plan falls into at
least one of two groups:

- the **last** house is not robbed → an ordinary row problem on houses `0 … n−2`;
- the **first** house is not robbed → an ordinary row problem on houses `1 … n−1`.

(Plans that use neither end belong to both groups, which is harmless when taking a maximum.) Inside each group
the circular constraint is satisfied automatically, because the house that would cause trouble has been removed.
The answer is the better of the two row answers.

"Remove or fix one element to turn a ring into a path" works for most circular DPs: circular subarray sums
(918), circular colourings, ring-shaped scheduling. For trees the corresponding move is "root it somewhere".

**The other way to say it: add a state.** Carry one bit through the DP, "was the first house robbed?", and use
it at the two places it matters (house 1 and the last house). That is the same two computations interleaved in
one loop; it shows the general technique of **enlarging the state with whatever the end of the computation needs
to know about its beginning**.

**The single-house case.** With one house both row ranges are empty and would give 0; the house is its own
neighbour only in a degenerate sense and can be robbed. Handle `n = 1` first.

## Approaches

### 1. Solve the row twice: without the first house, without the last

**Complexity.** Two passes: O(n) time, O(1) space (the Java version passes index bounds; the Python version
slices, which copies).

**Choose it when** asked this question.

<!-- code: two_linear_runs -->

### 2. One DP carrying whether the first house was robbed

**Complexity.** One pass, four rolling values.

**Choose it when** you want to show the "extra state bit" technique; the result is the same.

<!-- code: dp_first_house_flag -->

## The general form

See the table in problem 198. Circular variants handled by fixing one element:

- 213 House Robber II.
- 918 Maximum Sum Circular Subarray: best line subarray, or total minus the worst line subarray.
- 1388 Pizza With 3n Slices: a circle, exactly n non-adjacent picks: two line DPs with a count dimension.
- 134 Gas Station, 503 Next Greater Element II: circles handled by a clever start or by going round twice.

## Edge cases

- One house (it can be robbed); two houses (the larger one).
- The two richest houses are the first and the last.
- A best plan that uses neither end.
- Three houses (every pair is adjacent: the maximum single house).

## Related problems

- 198 House Robber, 337 House Robber III, 918 Maximum Sum Circular Subarray, 1388 Pizza With 3n Slices.
