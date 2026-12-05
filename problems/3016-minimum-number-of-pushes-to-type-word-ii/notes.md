## The task

Same as [problem 3014](../3014-minimum-number-of-pushes-to-type-word-i/README.md), but letters may repeat: assign letters to the 8 keys so
that typing `word` takes the fewest presses.

## Background

**Cheap spots for frequent letters.** The 8 first-press spots should hold the 8 most used letters, the next 8 spots the next 8 letters,
and so on. Sort the letter counts from high to low and multiply each by its number of presses.

## Approaches

### 1. Sort the letters by how often they appear; the 8 most frequent get 1 press, the next 8 get 2 presses, and so on

**Complexity.** O(n).

<!-- code: frequent_first -->

## The general form

*Cheap slots go to the most used items: sort by use, fill slots in order.*

- 3016 Minimum Number of Pushes to Type Word II.
- 1029 Two City Scheduling.

## Edge cases

- More than 8 different letters.

## Related problems

- 3014.
