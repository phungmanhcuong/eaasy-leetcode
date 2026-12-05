## The task

In a binary matrix any set of **columns** may be flipped (every cell of the column inverted). Return the
maximum number of rows that can be made **uniform** (all 0s or all 1s) at the same time.

## Background

**Which rows can be uniform together?** Fix a set of flipped columns. A row becomes all-0 exactly when the
flipped columns are the positions of its 1s; it becomes all-1 when they are the positions of its 0s. So a
single choice of columns makes rows `r` and `s` both uniform iff

```text
r == s        or        r == complement of s
```

Rows fall into groups of mutually "equal or complementary" rows; one choice of flips serves one whole group
and no row outside it. The answer is the size of the **largest group**.

**Canonical form.** Map a row and its complement to the same key: XOR every cell with the row's first cell,
which forces the pattern to start with 0. Count the keys with a hash map.

```text
[1, 0, 0] → [0, 1, 1]          [0, 1, 1] → [0, 1, 1]
```

**No search over column subsets** (there are `2^cols` of them): the structure of the problem reduces it to
counting identical patterns.

**Pattern.** *Objects equivalent under a symmetry (complement, rotation, shift): normalise and count.* 49
(anagrams), 249 (shifted strings), 2352 (equal row and column pairs), 1128 (equivalent dominoes), 835-style
translation counts.

## Approaches

### 1. Two rows can be made uniform together iff they are equal or complementary: XOR each row with its first cell and count identical patterns

**Complexity.** O(rows · cols) time and space.

<!-- code: normalise_rows -->

## The general form

See [problem 929](../0929-unique-email-addresses/README.md): canonical key + hash map.

- 1072 Flip Columns For Maximum Number of Equal Rows (rows up to complement).
- 1128 Number of Equivalent Domino Pairs (pairs up to order).
- 249 Group Shifted Strings, 49 Group Anagrams.
- 2352 Equal Row and Column Pairs.
- 861 Score After Flipping Matrix (flips chosen greedily for a different goal).

## Edge cases

- A single row or a single column (every row can be made uniform).
- Rows already uniform, of both kinds (they are complements of each other).
- All rows in different groups (1).

## Related problems

- 1128, 249, 861 Score After Flipping Matrix.
