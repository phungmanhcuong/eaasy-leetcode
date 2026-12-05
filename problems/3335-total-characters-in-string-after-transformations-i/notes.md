## The task

In one step, every `z` becomes `"ab"` and every other letter becomes the next letter. Return the length after `t` steps, modulo 10⁹ + 7.

## Background

**Only the counts matter.** Keep how many of each letter there are. One step moves each count to the next letter; the `z` count goes to both
`a` and `b`. Repeat `t` times and add up.

## Approaches

### 1. Only how many of each letter there are matters; each step moves every count one letter up, and the z count becomes both a and b; repeat t times

**Complexity.** O(26 t).

<!-- code: letter_counts -->

## The general form

*Strings that grow by rules per letter: track letter counts, not the string.*

- 3335 Total Characters in String After Transformations I.
- 3337 Total Characters in String After Transformations II.

## Edge cases

- Many `z`s (each one doubles).

## Related problems

- 3337.
