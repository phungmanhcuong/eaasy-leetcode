## The task

A cinema has `n` rows of 10 seats with aisles between seats 3 and 4 and between seats 7 and 8. A family of four
needs 4 adjacent seats in one row; an aisle may split them only exactly in the middle (seats 4–7). Some seats
are reserved. Return the most families that fit.

## Background

**Only three blocks matter in a row:** seats 2–5, seats 6–9, and the middle block 4–7. Seats 1 and 10 are
never useful.

- Both 2–5 and 6–9 free → 2 families.
- Otherwise, any one of the three blocks free → 1 family.

**Rows without any reservation** always fit 2 families. There can be up to 10⁹ rows, so do not loop over
them: count `2 × (rows without reservations)` directly, and only check the rows that appear in the
reservation list. A bitmask per row makes each block test one AND.

**Related:** 855 (exam room), 1349 (students taking an exam: bitmask rows).

## Approaches

### 1. Rows without reservations fit 2 families; for the others check the three 4-seat blocks (2-5, 4-7, 6-9) against a bitmask

**Complexity.** O(number of reservations).

<!-- code: rows_with_masks -->

## The general form

*Huge but mostly empty inputs: only process the parts that actually have data.*

- 1386 Cinema Seat Allocation.
- 1001 Grid Illumination.
- 1349 Maximum Students Taking Exam.

## Edge cases

- No reservations at all.
- Only aisle seats (1 and 10) reserved.
- Only the middle block free.

## Related problems

- 1001, 1349.
