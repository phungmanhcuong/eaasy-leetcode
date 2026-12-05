## The task

Replace every letter by a space; the digit runs that remain are numbers. Count the **different** numbers (leading
zeros do not make a difference: `"01"` and `"1"` are the same).

## Background

**Cut out the digit runs and normalise them.** Remove leading zeros (keep one `0` if the run is all zeros) and
put the text in a set.

**Keep them as text.** A run can have up to 1,000 digits, far too big for any number type; comparing the
normalised text is enough.

## Approaches

### 1. Cut the string into runs of digits, drop leading zeros, and count the different results

**Complexity.** O(n).

<!-- code: digit_runs -->

## The general form

*Count distinct things after normalising them: put the normalised form in a set.*

- 1805 Number of Different Integers in a String.
- 929 Unique Email Addresses.

## Edge cases

- Leading zeros.
- Numbers longer than 64 bits.

## Related problems

- 929.
