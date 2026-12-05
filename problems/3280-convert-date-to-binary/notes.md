## The task

Write each part of a date `yyyy-mm-dd` in binary, without leading zeros, keeping the dashes.

## Background

**Split, convert, join.**

## Approaches

### 1. Split the date at the dashes, write each part in binary (no leading zeros), and join them with dashes again

**Complexity.** O(1).

<!-- code: to_binary -->

## The general form

*Field-by-field conversion: split, convert each field, join.*

- 3280 Convert Date to Binary.
- 1507 Reformat Date.

## Edge cases

- Month or day `01` (becomes `1`).

## Related problems

- 1507.
