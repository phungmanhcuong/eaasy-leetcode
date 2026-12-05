## The task

Letters `a`–`i` are written as `1`–`9`, and letters `j`–`z` as `10#`–`26#`. Decode the string.

## Background

**Look ahead for the `#`.** At position `i`, if the character two places ahead is `#`, the next three
characters form a two-digit code; otherwise the single digit is the code. The input is always valid, so
this decides every case.

**Scanning from the right** also works: a `#` tells you to read the two digits before it.

**Related decoding problems:** 91 (decode ways: count the possible readings when there is no marker), 394
(decode string), 1374.

## Approaches

### 1. Scan left to right: if a '#' follows two characters later, read two digits, otherwise one

**Complexity.** O(n) time.

<!-- code: look_ahead -->

## The general form

*Decode a string with a marker that tells you the token length.*

- 1309 Decrypt String from Alphabet to Integer Mapping.
- 91 Decode Ways.
- 394 Decode String.

## Edge cases

- Only single digits.
- Only marked codes.
- A marked code right at the end.

## Related problems

- 91, 394.
