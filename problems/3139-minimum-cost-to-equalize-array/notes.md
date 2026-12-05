## The task

You may add 1 to one number for `cost1`, or add 1 to two **different** numbers for `cost2`. Make all numbers equal as cheaply as possible.
Answer modulo 10⁹ + 7.

## Background

**If a pair is not cheaper than two singles**, use singles only: raise everything to the maximum.

**Otherwise pair as much as possible.** Fix the final value `T`. Each number needs `T − x` steps of +1; call the total `S` and the largest
one (for the smallest number) `M`.

- If `M ≤ S − M`, the needs can be paired up almost completely: `S / 2` pairs, plus one single if `S` is odd.
- If `M > S − M`, the smallest number is the problem: it can pair with all the others (`S − M` pairs), and the rest of its steps are
  singles.

**Going above the maximum can help**, because raising `T` gives the other numbers more steps to pair with. Trying every `T` from `max` to
`2 · max` is enough.

## Approaches

### 1. If a pair costs no less than two singles, use singles only; otherwise try every final value T from max to 2 * max: pair up the needed +1s as much as possible (the biggest gap limits pairing) and pay singles for the rest

**Complexity.** O(n + max).

<!-- code: try_targets -->

## The general form

*Fill gaps with "pairs of different items": the biggest single gap limits how much can be paired.*

- 3139 Minimum Cost to Equalize Array.
- 1953 Maximum Number of Weeks for Which You Can Work.

## Edge cases

- One or two numbers (pairs cannot help).

## Related problems

- 1953.
