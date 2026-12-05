## The task

A jumbo burger uses 4 tomato slices and 1 cheese slice; a small burger uses 2 tomato slices and 1 cheese
slice. Use up **all** the tomato and cheese exactly. Return `[jumbo, small]`, or an empty list if it is
impossible.

## Background

**Two unknowns, two equations.**

```text
4J + 2S = tomato
 J +  S = cheese
```

Subtract twice the second equation from the first: `2J = tomato − 2 · cheese`. Then `S = cheese − J`.

**The answer must make sense.** Burgers come in whole, non-negative numbers, so reject the case when

- `tomato − 2 · cheese` is negative or odd (then `J` is not a whole non-negative number), or
- `S` comes out negative.

**Lesson.** When a problem describes a fixed recipe, write the equations first; a loop over all possible
counts is unnecessary.

## Approaches

### 1. Solve 4J + 2S = tomato, J + S = cheese; accept only whole, non-negative answers

**Complexity.** O(1).

<!-- code: solve_equations -->

## The general form

*Small systems of linear equations with an integer, non-negative answer.*

- 1276 Number of Burgers with No Waste of Ingredients.
- 2240 Number of Ways to Buy Pens and Pencils.
- 365 Water and Jug Problem.

## Edge cases

- Zero of both (0 and 0).
- Only one kind of burger.
- An odd number of tomato slices.
- Too much or too little tomato for the cheese.

## Related problems

- 2240, 365.
