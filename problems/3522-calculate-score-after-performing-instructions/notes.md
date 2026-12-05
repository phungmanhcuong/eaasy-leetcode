## The task

Start at index 0 with a score of 0. At an `add` instruction, add `values[i]` to the score and move to the next index. At a `jump`, move
`values[i]` steps. Stop when you leave the array or reach an index you already visited. Return the score.

## Background

**Just follow it.** Each index is visited at most once, so the walk takes at most `n` steps.

## Approaches

### 1. Follow the instructions from index 0, marking each visited index; stop when the walk leaves the array or comes back to a visited index

**Complexity.** O(n).

<!-- code: walk_until_repeat -->

## The general form

*Run a small program until it repeats: mark visited positions.*

- 3522 Calculate Score After Performing Instructions.
- 1306 Jump Game III.

## Edge cases

- A jump of 0 (a repeat right away).

## Related problems

- 1306.
