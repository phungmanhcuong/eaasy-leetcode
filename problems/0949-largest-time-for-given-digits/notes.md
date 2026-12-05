## The task

Using each of four given digits exactly once, form the **latest** valid 24-hour time `"HH:MM"`, or return an
empty string if none can be formed.

## Background

**The search space is tiny: enumerate it.** Four digits have 4! = 24 orders. For each, read `HH` and `MM`,
keep it if `HH < 24` and `MM < 60`, and remember the largest (compare as minutes since midnight). No
cleverness is needed, and none is advisable.

**Why not greedy.** "Put the largest possible digit first" fails: for `[2, 0, 6, 6]` choosing hour `20`
leaves minutes `66`; the answer is `06:26`. Each position's limit depends on the others (`2x` restricts the
second hour digit to 0-3; minutes need a digit ≤ 5 in the tens place): the interactions are exactly what
enumeration handles for free.

**The inverse enumeration.** There are only 1,440 times in a day. Walk down from 23:59 and return the first
whose digit multiset equals the input. Enumerate whichever side is smaller or simpler: the inputs'
arrangements (24) or the outputs (1,440).

**Formatting.** Zero-pad both fields (`%02d`): `"06:26"`, not `"6:26"`.

**Three nested loops for permutations of four.** With distinct indices `i, j, k` the fourth is
`6 − i − j − k` (0 + 1 + 2 + 3 = 6).

## Approaches

### 1. Try the 24 orders of the digits; keep the largest valid time

**Complexity.** 24 candidates.

**Choose it when** asked this question.

<!-- code: all_permutations -->

### 2. Walk the clock down from 23:59 and return the first time whose digits are the given ones

**Complexity.** At most 1,440 candidates.

<!-- code: count_down_the_clock -->

## The general form

*Small, irregular constraints: enumerate all candidates and validate.*

- 949 Largest Time for Given Digits.
- 681 Next Closest Time (reuse digits; walk the clock forwards).
- 401 Binary Watch (enumerate times, count bits).
- 1736 Latest Time by Replacing Hidden Digits (here greedy per position works).
- 2437 Number of Valid Clock Times.

## Edge cases

- No valid arrangement (empty string).
- `00:00`.
- A leading zero in the hours.
- Inputs where the largest hour makes the minutes invalid.

## Related problems

- 681 Next Closest Time, 401 Binary Watch, 1736.
