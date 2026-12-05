## The task

Mask a piece of personal information. An **e-mail** `name@domain` becomes lower case with the name reduced to
its first letter, five asterisks and its last letter. A **phone number** (10 to 13 digits among separators
`+ - ( )` and spaces) keeps only its last four digits: `***-***-XXXX`, preceded by `+*-`, `+**-` or `+***-`
when there is a country code of 1, 2 or 3 digits.

## Background

A **specification-following** problem: the algorithm is trivial; precision is the test.

**Step 1: classify.** The presence of `@` distinguishes the two formats.

**Step 2a: e-mail.**

- lower-case everything (name and domain);
- the masked name is always `first + "*****" + last`: **exactly five** asterisks regardless of the name's
  length (even for a two-letter name), so the length leaks nothing.

**Step 2b: phone.**

- **normalise first**: drop every non-digit; only the digits and their count matter;
- the last 10 digits are the local number: `***-***-` + the last four;
- the remaining `count − 10` digits are the country code: none → no prefix; otherwise `+`, that many
  asterisks, `-`.

**Normalise, then format** is the reusable shape: reduce the input to its essential data (lower-cased parts;
a digit string) before producing any output. Formatting directly from the raw input multiplies the cases.

## Approaches

### 1. An '@' means e-mail; otherwise keep the digits and format by their count

**Complexity.** O(n) time and space.

<!-- code: classify_and_format -->

## The general form

*Normalise a loosely formatted input, then print it in a canonical layout:*

- 831 Masking Personal Information.
- 482 License Key Formatting, 1694 Reformat Phone Number (regroup characters).
- 929 Unique Email Addresses (canonical e-mail).
- 468 Validate IP Address, 65 Valid Number (validation instead of formatting).
- 8 String to Integer (atoi).

## Edge cases

- A name of two letters (still five asterisks).
- Upper-case letters in the name or the domain.
- Phone numbers with 10, 11, 12 and 13 digits.
- Arbitrary separators between the digits.

## Related problems

- 482 License Key Formatting, 1694 Reformat Phone Number, 929 Unique Email Addresses.
