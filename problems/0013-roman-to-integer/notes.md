## The task

Convert a valid Roman numeral (1 to 3999) to an integer.

## Background

Roman numerals are *additive*: the value is the sum of the symbols, which are written from largest to smallest.
The six exceptions (IV, IX, XL, XC, CD, CM) put a smaller symbol **in front of** a larger one, and that symbol is
subtracted.

So the whole grammar reduces to one local rule: **a symbol counts negative exactly when a larger symbol follows
it.** A parsing task that can be decided by looking at one neighbour needs no state machine and no table of
two-character tokens.

The input is guaranteed valid. That matters: the rule gives "IIX" the value 10 and "IM" the value 999, neither
of which is a real numeral. Validation would be a separate job (a regular expression does it).

## Approaches

### 1. Subtract a symbol that stands before a larger one

For each symbol, look at the next one. Smaller than the next: subtract it. Otherwise: add it.

**Complexity.** Time O(n) for a string of length n (n ≤ 15), space O(1).

**Choose it when** asked this question.

<!-- code: left_to_right -->

### 2. From the right, compare with the largest seen

Walk from the last symbol to the first and remember the largest value seen. A symbol smaller than that is
subtracted. No look-ahead and no index bound test are needed.

**Complexity.** The same.

**Choose it when** the input arrives as a stream that can be read backwards, or to avoid the `i + 1` bound check.

<!-- code: right_to_left -->

## The general form

*Evaluate a sequence where the sign or meaning of an item depends on its neighbour:*

- **Roman numerals:** compare with the next symbol.
- **Expressions with unary minus or with precedence (224, 227 calculators):** keep the last operator and the last
  term; a later `*` or `/` changes what the previous term contributes.
- **"Next greater element" questions (496, 739):** the same comparison with what follows, kept on a stack when the
  relevant neighbour can be far away.

## Edge cases

- A single symbol.
- Each of the six subtractive pairs, at the start, in the middle and at the end.
- The longest numeral (MMMDCCCLXXXVIII, 15 symbols).

## Related problems

- 12 Integer to Roman, 273 Integer to English Words, 8 String to Integer (atoi).
