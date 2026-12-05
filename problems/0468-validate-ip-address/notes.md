## The task

Classify a string as a valid `"IPv4"` address, a valid `"IPv6"` address, or `"Neither"`, under these rules:

- **IPv4:** four parts separated by dots; each a decimal number from 0 to 255 without leading zeros.
- **IPv6:** eight groups separated by colons; each one to four hexadecimal digits (upper or lower case; leading
  zeros allowed; no `::` abbreviation).

## Background

No algorithmic idea is hidden here: the task is to **turn a written specification into checks without missing a
case**. That is a skill of its own, and the errors are always the same few.

**Structure the code like the specification:** decide the candidate format by the separator present, split, check
the **number of parts**, then validate **each part** with a small predicate. One function per format keeps the
rules apart.

**The cases that break naive solutions:**

| Input | Why it is invalid | What catches it |
|---|---|---|
| `1.1.1.1.` | empty fifth part | keep trailing empty parts when splitting; require exactly 4 |
| `01.1.1.1` | leading zero | length > 1 and first character `0` |
| `1e1.4.5.6`, `-1.1.1.1` | not all digits | check characters yourself; do not rely on a lenient parser |
| `256.1.1.1` | out of range | compare the value |
| `1.1.1.99999999999999999999` | would overflow an integer parse | limit the length to 3 before converting |
| `2001:db8::1` | empty group | every group must have 1 to 4 characters |
| `02001:…` | five characters in a group | length check |
| `…:037j:…` | not hexadecimal | character check |

**Library traps.**

- Java's `String.split` **drops trailing empty strings** unless called with a negative limit: `"1.1.1.1."`
  would yield four parts. Use `split("\\.", -1)`. The dot must be escaped (it is a regular expression).
- `Integer.parseInt` accepts a leading `+` or `-` and throws on overflow; Python's `int()` accepts spaces,
  underscores and non-ASCII digits, and `str.isdigit()` is true for characters such as `²`. Checking against an
  explicit set of allowed characters avoids all of it.

Reading a format definition and enumerating its failure modes before writing code is the method; a table like
the one above is the test plan.

## Approaches

### 1. Split on the separator and validate every part against the rules

**Complexity.** O(n) time and space.

<!-- code: split_and_check -->

## The general form

*Validate text against a precise format:*

- 468 Validate IP Address, 93 Restore IP Addresses (the same part rule, used to generate).
- 65 Valid Number (a state machine is cleaner than nested conditions).
- 8 String to Integer (atoi), 7 Reverse Integer (overflow while parsing).
- 1108 Defanging an IP Address, 831 Masking Personal Information (formatting).
- 591 Tag Validator (nested structure: a stack).

## Edge cases

- Empty parts at the start, in the middle and at the end.
- Leading zeros (forbidden in IPv4, allowed in IPv6).
- Values 0 and 255; the value 256.
- Upper- and lower-case hexadecimal digits.
- A string with neither or both separators.

## Related problems

- 93 Restore IP Addresses, 65 Valid Number, 8 String to Integer (atoi), 751.
