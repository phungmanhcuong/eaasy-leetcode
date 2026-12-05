## The task

Evaluate an expression that adds and subtracts fractions, such as `"-1/2+1/2+1/3"`, and return the result as an
**irreducible** fraction `"numerator/denominator"` (an integer result is written with denominator 1; zero is
`"0/1"`).

## Background

Three small pieces.

**1. Parsing.** The expression is a sequence of terms `[sign] digits / digits`. The first term may have no
sign. Read character by character (sign, then numerator, the slash, then denominator), or let a regular
expression pick out the triples. Numerators and denominators can have two digits (`10`), so single-character
parsing is wrong.

**2. Adding fractions.** Keep the running sum as a pair of integers:

```text
num/den + a/b = (num·b + a·den) / (den·b)
```

Attach the sign to the numerator; keep denominators positive. No floating point: `1/3` cannot be represented
exactly, and the answer must be an exact fraction.

**3. Reducing.** Divide numerator and denominator by their **greatest common divisor** (Euclid's algorithm,
problem 365). Doing it after every addition keeps the numbers small. `gcd(0, den) = den`, so a zero numerator
reduces to `0/1` without a special case. Take the gcd of the **absolute value** of the numerator so that the
sign stays in the numerator and the denominator stays positive.

(Using the least common multiple of the denominators instead of their product is an optimisation, not a
necessity, when the result is reduced each time.)

**Exact rational arithmetic** with a (numerator, denominator) pair and a gcd is the tool whenever fractions
must be compared or accumulated without rounding: slopes in problem 149, problem 166 (fraction to decimal),
972 (equal rational numbers).

## Approaches

### 1. Parse signed fractions one by one, add with cross-multiplication, reduce by the gcd

**Complexity.** O(number of terms) arithmetic steps, each with a gcd of small numbers.

<!-- code: parse_and_accumulate -->

## The general form

See the parse-compute-format list in [problem 537](../0537-complex-number-multiplication/README.md). Exact
fractions:

- 592 Fraction Addition and Subtraction.
- 166 Fraction to Recurring Decimal (long division with remainders in a map).
- 149 Max Points on a Line (slopes as reduced pairs).
- 1447 Simplified Fractions (gcd = 1).
- 640 Solve the Equation (coefficients collected while parsing).

## Edge cases

- A leading minus sign; the first term without a sign.
- Two-digit numerators and denominators.
- A result of zero (`0/1`) or an integer (`n/1`).
- Negative results (the sign goes with the numerator).

## Related problems

- 166 Fraction to Recurring Decimal, 537 Complex Number Multiplication, 640 Solve the Equation, 1071.
