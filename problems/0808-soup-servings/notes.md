## The task

Two soups A and B start with `n` ml each. Each turn one of four servings is chosen with probability 1/4:
(100, 0), (75, 25), (50, 50), (25, 75) ml of (A, B); if less is left, what remains is served. The process
stops when a soup is empty. Return P(A empties first) + ½ · P(both empty at the same time), within 10⁻⁵.
`n` can be 10⁹.

## Background

Three ideas, each a standard move.

**1. Scale the units.** All servings are multiples of 25 ml: measure in units of 25. The servings become
(4, 0), (3, 1), (2, 2), (1, 3). An amount that is not a multiple of 25 behaves like the next multiple (the last
partial unit is still consumed by one serving): `units = ⌈n / 25⌉`.

**2. A probability DP.** `prob(a, b)` with `a`, `b` units left:

```text
a ≤ 0 and b ≤ 0   →  0.5        (both empty together: counts half)
a ≤ 0             →  1
b ≤ 0             →  0
otherwise         →  ¼ · [prob(a−4, b) + prob(a−3, b−1) + prob(a−2, b−2) + prob(a−1, b−3)]
```

The order of the base cases matters: "both empty" must be tested first.

**3. The answer converges to 1: cut off large inputs.** Each turn removes on average 2.5 units of A and only
1.5 of B: A is drained faster, and the larger `n` is, the more certain it becomes that A empties first. The
probability increases with `n` and passes `1 − 10⁻⁵` at about `n = 4800`. Beyond that, returning 1 is within
the allowed error; so the table never needs more than about 192 × 192 states, **regardless of `n`**.

*How would one find the cut-off?* Compute the DP for increasing `n` and watch the values; the threshold is
read off experimentally. "The required precision makes large inputs trivial" is a recurring trick in
probability problems (837 has an exact window instead).

**Top-down or bottom-up.** The memoised recursion visits only reachable states; the table needs clamped
indices (`max(a − 4, 0)`), since "below zero" means "empty".

## Approaches

### 1. Memoised recursion on the remaining amounts in units of 25 ml; return 1 beyond a cut-off

**Complexity.** Bounded by the cut-off: fewer than 40 000 states.

**Choose it when** asked this question.

<!-- code: memo_probability -->

### 2. The same recurrence filled bottom-up

**Complexity.** The same bound.

**Choose it when** recursion depth is a concern.

<!-- code: table_probability -->

## The general form

See the random-walk table in [problem 688](../0688-knight-probability-in-chessboard/README.md).

*Probability of an outcome of a random process: DP over the state, averaging over the moves.*

- 808 Soup Servings (two remaining amounts; cut-off).
- 837 New 21 Game (sliding-window sum of probabilities).
- 688 Knight Probability in Chessboard, 576 Out of Boundary Paths.
- 1227 Airplane Seat Assignment Probability (closed form 1/2).
- 1230 Toss Strange Coins.

## Edge cases

- `n = 0` (both empty at once: 0.5).
- Amounts that are not multiples of 25 (round up).
- Huge `n` (answer 1 without computation).
- Small `n` where the first serving empties A in every case (0.625).

## Related problems

- 837 New 21 Game, 688 Knight Probability in Chessboard, 1227.
