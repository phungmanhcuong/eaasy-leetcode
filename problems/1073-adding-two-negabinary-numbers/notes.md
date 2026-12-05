## The task

Two numbers are given in **base −2** as arrays of bits (most significant first). Return their sum in the
same format, without leading zeros.

## Background

**Base −2 recap** (see [problem 1017](../1017-convert-to-base-2/README.md)): position `i` has weight
`(−2)^i`: `1, −2, 4, −8, …`.

**Addition column by column, with a twist in the carry.** In base 2, two units in a column equal one unit
in the next. In base −2, two units in a column equal **minus one** unit of the next column, because
`2 · (−2)^i = −(−2)^(i+1)`. So with `sum = a + b + carry`:

```text
digit = sum mod 2            (0 or 1)
carry = −(sum − digit) / 2   = −(sum >> 1)
```

The carry takes the values **−1, 0, 1**, and the column sum ranges over `−1 … 3`:

| sum | digit | carry |
|---|---|---|
| −1 | 1 | 1 |
| 0 | 0 | 0 |
| 1 | 1 | 0 |
| 2 | 0 | −1 |
| 3 | 1 | −1 |

`sum & 1` and an arithmetic right shift (floor division by 2) produce exactly this table, including the
negative row.

**Termination.** Continue while digits remain **or the carry is non-zero**; the carry dies out after at most
two extra columns.

**Leading zeros.** Unlike ordinary addition, the result can be much shorter than the inputs (`11 + 1`, i.e.
`−1 + 1`, is `0`): strip leading zeros, keeping one digit.

## Approaches

### 1. Add digit by digit from the right; the carry into the next (negated) position is -(sum >> 1) and can be -1, 0 or 1

**Complexity.** O(m + n) time and space.

<!-- code: add_with_carry -->

## The general form

See [problem 989](../0989-add-to-array-form-of-integer/README.md): positional addition with carry.

- 1073 Adding Two Negabinary Numbers (carry −1, 0, 1).
- 1017 Convert to Base -2.
- 67 Add Binary, 415 Add Strings, 2 Add Two Numbers.
- 43 Multiply Strings.

## Edge cases

- The sum is zero (`[0]`).
- Results shorter than the inputs (leading zeros).
- Results two digits longer (`1 + 1 = 110`).
- Different lengths.

## Related problems

- 1017 Convert to Base -2, 67 Add Binary, 989.
