## The task

Add the digits of a non-negative integer, repeat with the result until a single digit remains, and return it.
The follow-up asks for O(1) time with no loop or recursion.

## Background

**The digital root and casting out nines.** Because `10 ≡ 1 (mod 9)`, every power of ten is congruent to 1 as
well, so

```text
d₃·1000 + d₂·100 + d₁·10 + d₀  ≡  d₃ + d₂ + d₁ + d₀   (mod 9)
```

**a number and the sum of its digits leave the same remainder modulo 9.** Repeating the digit sum never changes
that remainder, and it ends at a single digit. So the final digit is determined by `num mod 9`:

| `num mod 9` | Result |
|---|---|
| 1 … 8 | that remainder |
| 0 | 9, unless `num` itself is 0 |

The two special cases merge into one expression with the standard **shift trick** for 1-based cycles:
`1 + (num − 1) mod 9` maps 1…9, 10…18, … onto 1…9. (Problem 168 used the same shift for the letters A–Z.) For
`num = 0` the answer is 0.

The same fact is the school test "a number is divisible by 9 (or 3) exactly when its digit sum is", and the old
bookkeeper's check of an addition by comparing digital roots.

**Simulation** is the honest first solution: the digit-sum loop of problem 202. A 10-digit number has a digit
sum of at most 90, which has a digit sum of at most 17, then at most 9: three rounds at most.

## Approaches

### 1. Closed form: 1 + (num − 1) mod 9

**Complexity.** O(1).

**Choose it when** the follow-up is asked; give the congruence argument with it.

<!-- code: formula -->

### 2. Add the digits until one digit is left

**Complexity.** O(number of digits) per round, at most three rounds for 32-bit input.

**Choose it when** asked the question plainly.

<!-- code: simulate -->

## The general form

*A repeated digit process whose outcome is fixed by a remainder:*

- 258 Add Digits (mod 9, base 10); in base `b` the same holds modulo `b − 1`.
- Divisibility tests: by 3 and 9 (digit sum), by 11 (alternating digit sum, since `10 ≡ −1`).
- 202 Happy Number: squares of digits: no closed form, a cycle to detect.
- 1945 Sum of Digits of String After Convert, 2520 / 2535-style digit-sum problems.
- 168 Excel Sheet Column Title: the same "subtract 1 before taking the remainder" shift.

## Edge cases

- 0 (the only input whose result is 0).
- Multiples of 9 (the result is 9, not 0).
- Single-digit inputs.

## Related problems

- 202 Happy Number, 263 Ugly Number, 168 Excel Sheet Column Title, 1085 Sum of Digits in the Minimum Number.
