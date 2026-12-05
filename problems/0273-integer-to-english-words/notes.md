## The task

Write a non-negative integer (below 2³¹) in English words, for example
`1234567 → "One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"`. Words are separated by
single spaces; there is no "and".

## Background

**English number names are base 1000.** The digits are read in groups of three from the right, and each group is
followed by its unit: (nothing), Thousand, Million, Billion.

```text
1 | 234 | 567      →   "One" Million  ·  "Two Hundred Thirty Four" Thousand  ·  "Five Hundred Sixty Seven"
```

So the problem splits into two small ones:

1. **A helper for 1 … 999.** Hundreds digit + "Hundred", then the last two digits.
2. **A loop over the groups**, attaching the unit names.

**The irregular part of English is below 20.** One … Nineteen are individual words (Eleven, Twelve, Thirteen do
not follow a pattern), so the last two digits are handled as: below 20 → one table lookup; otherwise a tens word
(Twenty … Ninety) and, if the last digit is not 0, a ones word. Three tables hold all the vocabulary.

**The bugs are all about what to leave out.**

- **Zero.** The number 0 is "Zero"; inside a larger number a zero digit or an all-zero group produces **no**
  words. `1000010` is "One Million Ten": the thousands group is empty and its unit word must be dropped too.
- **Spaces.** Building the text by concatenating pieces with spaces produces double or trailing spaces whenever
  a piece is empty. Collect **words in a list and join them once**; then spacing cannot go wrong. (The recursive
  Java version uses the other safe convention: every piece ends with exactly one space, and the result is
  trimmed.)

This is the conversion of problems 12 (Roman numerals) and 168 (column titles) again: take the largest unit
that fits, emit it, continue with the rest. The recursive solution states exactly that.

## Approaches

### 1. Split into groups of three digits; one helper for 0–999

**Complexity.** At most four groups: constant work.

**Choose it when** asked this question.

<!-- code: chunks_of_three -->

### 2. Recursion on the largest unit that fits

`words(n)` = `words(n / unit) + unit name + words(n % unit)` for the largest of Billion, Million, Thousand,
Hundred that fits, with the two tables at the bottom.

**Complexity.** Constant; the recursion depth is at most a handful of calls.

**Choose it when** you prefer the definition-shaped version.

<!-- code: recursive -->

## The general form

*Render a number in a notation with named units:* largest unit first, recursively or in a loop.

- 273 Integer to English Words; 12 Integer to Roman; 168 Excel Sheet Column Title.
- Formatting durations ("2 hours 5 minutes"), file sizes, currency amounts: the same unit ladder.
- 2 / 415 / 43: the opposite problem class (arithmetic on text numbers).

## Edge cases

- 0.
- Numbers below 20, round tens, exact hundreds, thousands, millions, billions.
- An empty group in the middle (`1000010`, `1000000001`).
- The largest 32-bit value.

## Related problems

- 12 Integer to Roman, 13 Roman to Integer, 168 Excel Sheet Column Title, 8 String to Integer (atoi).
