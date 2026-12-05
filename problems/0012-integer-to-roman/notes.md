## The task

Write an integer from 1 to 3999 as a Roman numeral. The symbols are I = 1, V = 5, X = 10, L = 50, C = 100,
D = 500, M = 1000; 4 and 9 at each decimal place use the subtractive forms IV, IX, XL, XC, CD, CM.

## Background

**A numeral system is a list of "coins".** Writing a number means paying its value with symbols. If the six
subtractive forms are treated as symbols of their own, there are 13 coins:

```text
M 1000 · CM 900 · D 500 · CD 400 · C 100 · XC 90 · L 50 · XL 40 · X 10 · IX 9 · V 5 · IV 4 · I 1
```

**When greedy works.** "Always take the largest coin that fits" is not correct for every coin system (with coins
1, 3, 4 the amount 6 is best paid 3 + 3, not 4 + 1 + 1). It is correct here because Roman numerals are a decimal
positional system in disguise: each decimal digit is written on its own with the symbols of its place, and the
places do not interact. The 13-coin list is built so that greedy reproduces exactly that per-digit writing.

Seeing that structure gives the second approach: no loop at all, one table lookup per decimal digit.

## Approaches

### 1. Greedy over 13 symbols

Go through the symbols from largest to smallest; append each one as often as it fits.

**Complexity.** The input is bounded (≤ 3999) and the output is at most 15 characters, so time and space are O(1).

**Choose it when** asked this question: the table is short and the loop is three lines.

<!-- code: greedy_table -->

### 2. One table per decimal digit

Write the numerals for 0–9 of every place once; the answer is the concatenation of four lookups.

**Complexity.** O(1), with no loop and no subtraction.

**Choose it when** speed matters or you want to make the "positional system" structure visible. The price is 34
table entries instead of 13.

<!-- code: digit_tables -->

## The general form

*Convert a value into a notation by repeatedly taking the largest unit:*

- **Roman numerals:** this problem; the inverse is 13.
- **Number to English words (273):** units are Billion, Million, Thousand, then a three-digit helper.
- **Base conversion (168 Excel columns, 504 base 7):** units are powers of the base; done from the low end with
  `% base`.
- **Coin change (322):** the same picture where greedy is *not* guaranteed, and dynamic programming is needed.
  Knowing why greedy works here and fails there is the lesson.

## Edge cases

- 4, 9, 40, 90, 400, 900 and combinations of them (944 = CMXLIV).
- 1 and 3999.
- Zeros inside the number (1005 = MV).

## Related problems

- 13 Roman to Integer, 273 Integer to English Words, 168 Excel Sheet Column Title, 322 Coin Change.
