## The task

You rolled a `k`-sided die. Return the length of the shortest sequence of values that does **not** appear as a
subsequence of the rolls.

## Background

**Cut the rolls into rounds.** Walk the rolls and collect values; as soon as all `k` values have appeared, close a round
and start a new one.

**Why rounds matter.** Within one round every value appears, so any sequence of length `r` can be found by taking its
`i`-th value from round `i`. And for length `r + 1`: build the missing sequence by choosing, for each round, the value
that appeared **last** in it (it closed the round), and then a value missing from the unfinished last part. That
sequence cannot be found. So the answer is `rounds + 1`.

## Approaches

### 1. Walk the rolls collecting different values; each time all k values have appeared, one more 'round' is complete and you start a new set; with r complete rounds every sequence of length r exists, so the answer is r + 1

**Complexity.** O(n).

<!-- code: complete_rounds -->

## The general form

*"Shortest missing subsequence": count greedy rounds that contain everything.*

- 2350 Shortest Impossible Sequence of Rolls.
- 392 Is Subsequence.

## Edge cases

- Some value never appears (answer 1).

## Related problems

- 392.
