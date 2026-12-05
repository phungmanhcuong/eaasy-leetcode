## The task

Write a string in a zigzag over `numRows` rows (down the first column, diagonally up, down again, …), then read
the rows from top to bottom, each from left to right. Return that text.

```text
P   A   H   N
A P L S I I G        numRows = 3  ->  "PAHNAPLSIIGYIR"
Y   I   R
```

## Background

This is a **simulation** problem: nothing has to be discovered, the described process has to be carried out
without mistakes. Two standard ways exist for such problems:

- **Simulate the process** and collect the result (here: which row does each character land in?).
- **Find the formula** for where each element ends up, and read it directly.

The picture is **periodic**: the row index goes `0, 1, …, r−1, r−2, …, 1` and repeats, a period of `2(r − 1)`
characters. Spotting the period is what turns a simulation into index arithmetic.

Note that the horizontal position of a character never matters: only its row does. Dropping the part of the
picture that does not affect the answer is a common first simplification.

## Approaches

### 1. Fill the rows while walking down and up

Keep one text buffer per row and a current row with a direction. Append each character to the current row; turn
around at the top and bottom rows.

**Complexity.** Time O(n), space O(n) for the buffers.

**Choose it when** asked this question: it follows the statement and is easy to get right.

<!-- code: rows -->

### 2. Read each row directly with the period 2(r − 1)

Within one period starting at `base`, row `row` holds the character `base + row` (on the way down) and, for the
inner rows only, `base + period − row` (on the way up). The first and last rows have one character per period,
because there the way down and the way up meet.

**Complexity.** Time O(n), no buffers besides the output.

**Choose it when** extra memory matters or the text is read from random-access storage.

<!-- code: by_formula -->

## The general form

*Distribute a sequence over rows by a periodic pattern, then read row by row.* The same two options (simulate with
a direction flag, or use the period) solve:

- diagonal and anti-diagonal matrix walks (498 Diagonal Traverse);
- spiral walks (54, 59), where the direction changes at walls instead of at fixed rows;
- "decode the slanted cipher" (2075), the inverse direction of this problem.

The "bounce between 0 and r−1" index has a closed form worth knowing: `row = r − 1 − |(i mod period) − (r − 1)|`.

## Edge cases

- `numRows = 1`: the direction logic would never turn around (or divide by a period of 0); return the text.
- `numRows ≥ len(s)`: one column; the text is unchanged.
- Two rows: there are no inner rows.

## Related problems

- 498 Diagonal Traverse, 54 Spiral Matrix, 2075 Decode the Slanted Ciphertext.
