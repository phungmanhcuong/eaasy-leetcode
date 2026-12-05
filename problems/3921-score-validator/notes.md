## The task

Go through the events: a number adds that many points, `"W"` adds 1 to a counter, `"WD"` and `"NB"` add 1 point each. Stop when the counter reaches
10. Return `[score, counter]`.

## Background

**Follow the rules in order,** checking the stop rule before each event.

## Approaches

### 1. Go through the events, adding runs and extras to the score and counting wickets, and stop as soon as the wicket count reaches 10

**Complexity.** O(n).

<!-- code: process_events -->

## The general form

*Rule-by-rule simulation with an early stop.*

- 3921 Score Validator.
- 682 Baseball Game.

## Edge cases

- Events after the tenth `"W"` (ignored).

## Related problems

- 682.
