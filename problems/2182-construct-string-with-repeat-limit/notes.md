## The task

Using letters from `s` (not necessarily all of them), build the largest string in dictionary order in which no letter
appears more than `repeatLimit` times in a row.

## Background

**Largest letters first.** Write the biggest letter as often as allowed. When its run hits the limit and copies are
still left, write **one** copy of the next biggest letter as a break, then go back to the big letter. Using only one
copy keeps the string as large as possible.

**When no smaller letter is left,** the remaining copies of the big letter cannot be used; stop.

## Approaches

### 1. Count letters; always write the largest letter left, at most repeatLimit times in a row; when the limit is hit, write one copy of the next largest letter as a break, then go back

**Complexity.** O(n · 26).

<!-- code: largest_with_breaks -->

## The general form

*Largest string under a "no long runs" rule: greedy by letter count, with one-letter breaks.*

- 2182 Construct String With Repeat Limit.
- 984 String Without AAA or BBB.
- 767 Reorganize String.

## Edge cases

- Only one kind of letter.

## Related problems

- 984, 767.
