## The task

Exactly one of `buckets` buckets is poisoned. A pig that drinks from it dies `minutesToDie` minutes later. You
have `minutesToTest` minutes in total and may let pigs drink from any set of buckets at chosen times. Return the
minimum number of pigs that guarantees finding the poisoned bucket.

## Background

**An information argument.** Forget the pigs' feelings and count **outcomes**. With `r = minutesToTest /
minutesToDie` rounds of testing, each pig ends in one of `r + 1` states: died after round 1, after round 2, …,
after round `r`, or survived. With `p` pigs the experiment has at most

```text
(r + 1)^p     distinguishable outcomes
```

To identify one of `buckets` candidates, every candidate needs its own outcome: `(r + 1)^p ≥ buckets`. That is
a lower bound on `p`.

**The bound is achievable: write the bucket numbers in base `r + 1`.** Give every bucket a `p`-digit label in
base `r + 1`. Pig number `d` handles digit `d`: in round `t` it drinks from all buckets whose `d`-th digit is
`t` (buckets with digit 0 it never touches). If the pig dies after round `t`, the poisoned bucket's `d`-th digit
is `t`; if it survives, the digit is 0. All digits together spell the label.

```text
one round (r = 1):  binary. 3 pigs test 8 buckets: pig d drinks from the buckets whose bit d is 1.
four rounds, 2 pigs: a 5 × 5 grid; one pig drinks a row per round, the other a column per round.
```

So the answer is the smallest `p` with `(r + 1)^p ≥ buckets`, i.e. `⌈log(buckets) / log(r + 1)⌉`.

**Compute it with integers.** The logarithm formula is exact mathematics and treacherous in floating point
(`log(125) / log(5)` evaluates to 3.0000000000000004, whose ceiling is 4). Multiply up in a loop instead.

**The method.** *How many yes/no (or k-way) experiments are needed to single out one of N possibilities?* Count
the outcomes, then find an encoding that uses them all. The same reasoning bounds comparison sorting
(log₂ n! comparisons), solves weighing puzzles (3 outcomes per weighing), and explains binary search.

## Approaches

### 1. Each pig has (rounds + 1) outcomes: find the smallest p with (rounds + 1)^p >= buckets

**Complexity.** O(log buckets) multiplications.

<!-- code: states_per_pig -->

## The general form

*Identify one item among N with tests that each have k outcomes: ⌈log_k N⌉ tests, by a base-k encoding.*

- 458 Poor Pigs (k = rounds + 1 outcomes per pig).
- 374 Guess Number, 278 First Bad Version (k = 2 per query: binary search).
- 887 Super Egg Drop (limited "failures": a different count, by DP on eggs and trials).
- 12-coin weighing puzzles (k = 3 per weighing).
- 1284 / 864-style state encodings in a few bits.

## Edge cases

- One bucket (no test needed: 0 pigs).
- `buckets` an exact power of `r + 1`, and one more than that.
- A testing time that is not a multiple of the dying time (only whole rounds count).
- Floating-point logarithms off by one.

## Related problems

- 887 Super Egg Drop, 374 Guess Number Higher or Lower, 319 Bulb Switcher, 292 Nim Game.
