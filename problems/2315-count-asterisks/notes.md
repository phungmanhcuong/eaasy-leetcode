## The task

Bars `|` come in pairs (1st with 2nd, 3rd with 4th, …). Count the `*` characters that are **not** between the bars of a
pair.

## Background

**A flag that flips at every bar.** Outside → inside → outside … Count stars only while outside.

(Splitting by `|` gives pieces where the even-numbered ones are outside, which is a one-line version.)

## Approaches

### 1. Walk the string with a flag that flips at every '|'; count the '*' while the flag says we are outside a pair

**Complexity.** O(n).

<!-- code: inside_flag -->

## The general form

*Inside/outside markers: flip a flag at each marker.*

- 2315 Count Asterisks.
- 1614 Maximum Nesting Depth of the Parentheses.

## Edge cases

- No bars.

## Related problems

- 1614.
