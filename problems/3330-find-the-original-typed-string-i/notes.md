## The task

Alice typed a word, but she may have held one key too long (at most once), which repeated a letter. How many different words could she have
meant?

## Background

**Only one run can be too long.** A run of `L` equal letters could have been any length from 1 to `L` if the slip happened there: `L − 1` other
options. Add these over all runs, plus 1 for "no slip". That equals 1 + the number of places where a letter equals the one before it.

## Approaches

### 1. At most one key was held too long, and only inside a run of equal letters; a run of length L allows L - 1 shorter originals; add those to the 1 case where nothing went wrong

**Complexity.** O(n).

<!-- code: run_extras -->

## The general form

*Count by runs of equal letters.*

- 3330 Find the Original Typed String I.
- 3333 Find the Original Typed String II.

## Edge cases

- No repeated letters (1).

## Related problems

- 3333.
