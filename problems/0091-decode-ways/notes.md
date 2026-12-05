## The task

Letters are encoded as numbers: A → 1, B → 2, …, Z → 26. Given a string of digits, count the ways to split it
into such numbers. A number may not have a leading zero, so `"06"` is not a valid piece.

## Background

**Climbing stairs with conditions.** Problem 70 counted ways to reach step `n` with steps of 1 or 2. Here a "step"
consumes one or two **digits**, and each step is allowed only if the digits form a valid letter:

```text
ways(i) = [ last digit is 1..9 ]         · ways(i − 1)
        + [ last two digits are 10..26 ] · ways(i − 2)
```

where `ways(i)` counts the decodings of the first `i` characters and `ways(0) = 1` (the empty prefix has exactly
one decoding: nothing). The same four-step recipe as in problem 70: state, transition, base cases, order.

**Zero is the whole difficulty.** `0` is not a letter by itself and can only appear as the second digit of 10 or
20. The recurrence handles every case without special code, *if both conditions are written as ranges*:

| Text | one-digit rule | two-digit rule | result |
|---|---|---|---|
| `"10"` | 0: no | 10: yes | 1 |
| `"30"` | 0: no | 30: no | 0 |
| `"06"` | — (starts with 0) | 06 = 6 < 10: no | 0 |
| `"27"` | 7: yes | 27: no | 1 |

The two-digit test is `10 ≤ value ≤ 26`, not `value ≤ 26`: the lower bound is what rejects `"06"`.

**Order of magnitude.** A string of all 1s has Fibonacci-many decodings; the statement guarantees the answer
fits in 32 bits.

## Approaches

### 1. Left to right with two rolling values

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: two_variables -->

### 2. Recursion from each position with memo

`ways(i)` = number of decodings of the suffix from `i`: take one digit, or two if they form 10 … 26. A suffix
that starts with `0` has none.

**Complexity.** Time O(n), space O(n).

**Choose it when** deriving the solution: "what can the next piece be?" is the natural first question, and the
memo is the only addition.

<!-- code: memo_recursion -->

## The general form

*Count the ways to cut a string into valid pieces:* `ways(i) = Σ ways(i − len)` over the piece lengths `len` whose
piece ending at `i` is valid.

| Problem | Valid piece |
|---|---|
| 91 Decode Ways | a number 1 … 26 without leading zero |
| 639 Decode Ways II | the same with `*` wildcards: multiply by the number of readings |
| 139 Word Break | a dictionary word (boolean instead of a count) |
| 140 Word Break II | list the cuts: backtracking guided by the DP |
| 93 Restore IP Addresses | 0 … 255 without leading zero, exactly four pieces |
| 1416 Restore The Array | a number in [1, k] |

## Edge cases

- A leading `0`; a `0` that cannot attach to the digit before it (`30`, `100`).
- `10` and `20`: exactly one way.
- 26 versus 27.
- A single character.

## Related problems

- 70 Climbing Stairs, 639 Decode Ways II, 139 Word Break, 93 Restore IP Addresses.
