## The task

Spreadsheet columns are named A, B, …, Z, AA, AB, …. Given a column name, return its number (A is 1).

## Background

The inverse of [problem 168](../0168-excel-sheet-column-title/README.md). A name is a number written with the
"digits" A = 1 … Z = 26 in base 26 (bijective numeration: there is no zero digit):

```text
"ZY" = 26 · 26 + 25 = 701
```

Reading a number from its digits is easier than producing them: no "subtract 1" adjustment is needed, because a
digit value of 26 causes no trouble when *adding*.

**Horner's rule.** Evaluate left to right, keeping the value of the part read so far:

```text
value = value × base + digit
```

Each step shifts everything read one place to the left and appends the new digit. This is the "append a digit"
step of problems 7 and 8, and the standard way to evaluate a polynomial with one multiplication per term; it
needs no explicit powers.

The alternative, right to left with a running power of the base, adds `digit × 26ᵏ` terms. It works, with one
trap in fixed-width arithmetic: the power variable is multiplied once more after the last letter and can
overflow even when the answer fits.

## Approaches

### 1. Left to right: result × 26 + letter value

**Complexity.** One step per letter: O(n) for a title of n letters (n ≤ 7).

**Choose it when** asked this question.

<!-- code: horner -->

### 2. Right to left with growing powers of 26

**Complexity.** The same.

**Choose it when** explaining place values directly.

<!-- code: powers_from_right -->

## The general form

*Read a number from a string of digits, in any base:* Horner's rule with the right digit mapping.

- 171 Excel Sheet Column Number (base 26, digits 1–26).
- 8 String to Integer (atoi), 65 Valid Number: base 10 with validation.
- 13 Roman to Integer: not positional; a neighbour rule instead.
- 1290 Convert Binary Number in a Linked List to Integer: base 2 over list nodes (`value × 2 + bit`).
- Rolling hashes (28, 187): Horner's rule modulo a prime.

## Edge cases

- Single letters, including Z = 26.
- AA = 27 (the first two-letter name).
- The largest title that fits in 32 bits, "FXSHRXW".

## Related problems

- 168 Excel Sheet Column Title, 8 String to Integer (atoi), 13 Roman to Integer, 1290.
