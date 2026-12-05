## The task

Go through the questions in order. Solving question `i` earns its points but makes you skip the next `brainpower[i]`
questions; or you may skip it. Return the most points possible.

## Background

**Look at the choice for each question from the back.** If you know the best score from every later question on,
question `i` has two options:

- skip it: `best[i + 1]`;
- solve it: its points, plus the best from the first question you are allowed to answer next.

Solving affects only questions **after** `i`, so filling the table from the back works.

## Approaches

### 1. best[i] = most points from question i onwards: either skip it (best[i + 1]) or solve it and jump past the questions it blocks (points + best[i + brainpower + 1])

**Complexity.** O(n).

<!-- code: dp_from_back -->

## The general form

See [problem 198](../0198-house-robber/README.md): take-or-skip DP, where taking blocks the next few items.

- 2140 Solving Questions With Brainpower.
- 198 House Robber.

## Edge cases

- A skip that runs past the end.
- Totals above 32 bits.

## Related problems

- 198.
