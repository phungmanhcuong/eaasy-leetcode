## The task

Can the digit string be cut into two or more pieces whose values go down by exactly 1 each time (like
`"050043"` = 05, 004, 3)?

## Background

**Only the first number is a real choice.** Once it is fixed, every next number must be exactly one less, so the
rest is forced: read digits until the value equals the wanted number (leading zeros are allowed, so keep reading
a little further if needed), and stop as soon as the value is too big.

**Big numbers.** The string has up to 20 digits. A piece with that many significant digits would leave nothing
for the other pieces, so values above 10¹⁸ can be ignored, and 64-bit numbers are enough.

## Approaches

### 1. Try every length for the first number; after that each next number is forced (one less), so just check the rest of the string matches it

**Complexity.** O(n²) roughly.

<!-- code: try_first_piece -->

## The general form

*Split a string into numbers following a rule: try the first piece; the rule fixes the rest.*

- 1849 Splitting a String Into Descending Consecutive Values.
- 306 Additive Number.

## Edge cases

- Leading zeros in pieces.
- Ending at 0.
- Only one piece (not allowed).

## Related problems

- 306.
