## The task

Return the *defanged* form of an IPv4 address: every `.` replaced by `[.]`.

## Background

**A character-by-character rewrite.** Build the output in a string builder; a dot becomes three characters.
Strings are immutable in Java and Python: repeated `+=` concatenation in a loop is quadratic in general, a
builder (or `join`, or the library `replace`) is linear.

**Library calls.** `str.replace(".", "[.]")` in Python; `address.replace(".", "[.]")` in Java (the
`replace` method takes literal text; `replaceAll` takes a **regular expression**, in which `.` means "any
character" and must be escaped as `"\\."`).

**Why "defang".** Security tools rewrite addresses and URLs this way so that they cannot be clicked or
resolved by accident.

## Approaches

### 1. Copy the characters, writing [.] for every dot

**Complexity.** O(n) time and space.

<!-- code: replace_dots -->

## The general form

*Rewrite a string by a per-character rule:*

- 1108 Defanging an IP Address.
- 709 To Lower Case, 1119 Remove Vowels from a String.
- 1410 HTML Entity Parser (multi-character patterns).
- 468 Validate IP Address, 93 Restore IP Addresses (the harder IP questions).

## Edge cases

- Dots only between numbers (the input is a valid address: exactly three).

## Related problems

- 468 Validate IP Address, 93 Restore IP Addresses.
