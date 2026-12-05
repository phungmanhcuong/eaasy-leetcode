## The task

Spreadsheet columns are named A, B, …, Z, AA, AB, …, AZ, BA, …, ZZ, AAA, …. Given a column number (1 for A),
return its name.

## Background

**This is not base 26.** Ordinary base 26 has digits 0–25, and "0" exists. Here the digits are 1–26 (A–Z) and
there is **no zero**: after Z (26) comes AA (27), not "A0". Such a system is called *bijective base-26
numeration*: every positive integer has exactly one name, with no leading-zero ambiguity.

The value of a name is still positional:

```text
"ZY" = 26 · 26¹ + 25 · 26⁰ = 701          each letter is worth 1..26
```

**Extracting the last letter.** In ordinary base conversion the last digit is `n % 26` and the rest is `n / 26`.
With digits 1–26 that breaks at multiples of 26: `26 % 26 = 0` is not a letter, and `26 / 26 = 1` would wrongly
leave an "A" in front. The fix is one line: **subtract 1 first**. Then `(n − 1) % 26` is in 0–25 and maps to
A–Z, and `(n − 1) / 26` is the number that names the remaining letters.

```text
n = 701:  700 % 26 = 24 → 'Y',  700 / 26 = 26
n =  26:   25 % 26 = 25 → 'Z',   25 / 26 = 0          result "ZY"
```

Why it is right: write `n = 26·q + d` with `1 ≤ d ≤ 26`. Then `n − 1 = 26·q + (d − 1)` with `0 ≤ d − 1 ≤ 25`, so
the division yields exactly `q` and `d − 1`.

The "shift by one to turn 1-based into 0-based before using `%`" trick appears wherever cyclic counting starts at
1: weekdays, months, 1-indexed circular arrays, the Josephus problem.

## Approaches

### 1. Repeated division by 26 after subtracting 1

**Complexity.** One step per letter: O(log₂₆ n), at most 7 letters for a 32-bit number.

**Choose it when** asked this question.

<!-- code: iterative -->

### 2. Recursion: the title of the higher part, then the last letter

**Complexity.** The same; the letters come out in the right order without a reversal.

<!-- code: recursive -->

## The general form

*Convert between numbers and positional names:*

- 168 Excel Sheet Column Title (number → name) and 171 (name → number): bijective base 26.
- 12 / 13 Roman numerals, 273 Integer to English Words: non-positional or mixed systems.
- 504 Base 7, 405 Convert a Number to Hexadecimal, 1017 Convert to Base −2: ordinary and unusual bases.
- 60 Permutation Sequence: the factorial number system, with the same "subtract 1 to count from 0" step.

## Edge cases

- 26 → "Z" and 27 → "AA" (the boundary where the missing zero shows).
- Multiples of 26: 52 → "AZ", 702 → "ZZ".
- The largest 32-bit number.

## Related problems

- 171 Excel Sheet Column Number, 504 Base 7, 405 Convert a Number to Hexadecimal, 12 Integer to Roman.
