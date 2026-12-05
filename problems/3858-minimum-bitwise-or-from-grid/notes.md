## The task

Pick one number from each row. Return the smallest possible bitwise OR of the picked numbers.

## Background

**Highest bits first.** Keeping a high bit out of the OR is worth more than all lower bits. So go from the top bit down and try to *ban* each bit:
the ban stays if every row still has a number with none of the banned bits.

**Why the rest are forced.** If banning a bit fails, some row's allowed numbers all have that bit, so the OR must contain it. So the answer is exactly
the bits that could not be banned (numbers are below 2¹⁷).

## Approaches

### 1. Decide bits from the highest: try to keep a bit out of the answer by forbidding it, and keep the ban only if every row still has a number that avoids all banned bits; the answer is every bit that could not be banned

**Complexity.** O(17 · m · n).

<!-- code: forbid_bits_from_top -->

## The general form

*Minimise an OR (or maximise an AND): decide bits from the top with a feasibility check.*

- 3858 Minimum Bitwise OR From Grid.
- 3022 Minimize OR of Remaining Elements Using Operations.

## Edge cases

- One row (its smallest number).

## Related problems

- 3022, 3806.
