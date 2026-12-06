## The task

Letters are encoded as numbers (`A = 1 … Z = 26`). An encoded string may contain `*`, which stands for any digit
from **1 to 9**. Count the ways to decode the string, modulo 10⁹ + 7.

## Background

[Problem 91](../0091-decode-ways/README.md) with wildcards. The structure of the DP is unchanged; only the
**number of ways** each step can be taken becomes larger than 1.

**The recurrence.** The last letter of a decoding covers either one character or two:

```text
ways(i) = ways(i−1) · single(s[i])  +  ways(i−2) · pair(s[i−1], s[i])
```

In problem 91, `single` and `pair` are 0 or 1 ("valid or not"). Here they **count** the digit assignments of
the characters involved that make them one valid letter.

**One character.**

| Character | Ways |
|---|---|
| `*` | 9 (1 … 9) |
| `0` | 0 |
| `1 … 9` | 1 |

**Two characters as one letter (10 … 26).**

| First | Second | Ways | Which |
|---|---|---|---|
| `*` | `*` | 15 | 11 … 19 (9) and 21 … 26 (6) |
| `*` | `0 … 6` | 2 | 1d and 2d |
| `*` | `7 … 9` | 1 | 1d only |
| `1` | `*` | 9 | 11 … 19 |
| `2` | `*` | 6 | 21 … 26 |
| other digit | `*` | 0 | |
| digit | digit | 1 if the value is 10 … 26, else 0 | |

The traps: `*` never stands for 0, so `**` is 15 and not 17 (10 and 20 are excluded), while `*0` is 2 (10 and
20, with the star as 1 or 2).

**Isolate the case analysis.** Writing `single` and `pair` as two small functions keeps the DP loop identical
to problem 91's and makes each case testable by itself. This separation (a generic recurrence with a
problem-specific weight function) is the reusable design.

**Modulo.** Products of a count below 10⁹ + 7 with a factor up to 15 need 64-bit arithmetic before reduction.

## Approaches

### 1. DP with two rolling values; count the ways for one character and for a pair

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: dp_two_variables -->

### 2. The same recurrence top-down

**Complexity.** O(n) time and space; the recursion depth is n (10⁵ here), so the iterative form is safer. Measured: on a default Java stack it crashes on 100,000 zeros. LeetCode still accepted it (76 ms), so its tests are not that deep or its stack is larger. Approach 1 is the safe choice.

<!-- code: memo_recursion -->

## The general form

*Count parses of a string where each step consumes one or two symbols, with weights:*

- 91 Decode Ways (weights 0 / 1).
- 639 Decode Ways II (weights = number of digit assignments).
- 70 Climbing Stairs, 509 Fibonacci Number (all weights 1).
- 2266 Count Number of Texts (steps of up to 3 or 4 equal keys).
- 1416 Restore The Array (steps of up to 10 digits).

## Edge cases

- A leading `0`, and a `0` that cannot be attached to a 1 or 2.
- `*0`, `**`, `1*`, `2*`, `3*` (each a separate row of the table).
- A single character.
- Long strings (the modulus).

## Related problems

- 91 Decode Ways, 70 Climbing Stairs, 1416 Restore The Array, 2266 Count Number of Texts.
