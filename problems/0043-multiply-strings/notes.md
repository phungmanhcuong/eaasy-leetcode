## The task

Multiply two non-negative integers given as decimal strings (up to 200 digits each) and return the product as a
string. Built-in big-integer types and direct conversion of the inputs to integers are not allowed.

## Background

**Where each digit product lands.** Write the numbers with index 0 as the highest digit. Digit `i` of the first
number has place value 10^(m−1−i), digit `j` of the second 10^(n−1−j). Their product has place value
10^(m+n−2−i−j), which in a result array of length `m + n` is index `i + j + 1`; its carry goes to index `i + j`.

```text
        1 2 3          index:        0 1 2
      x 4 5 6                        0 1 2
      -------
  result index   0 1 2 3 4 5         3 x 6 = 18  ->  8 at index 2+2+1 = 5, carry 1 to index 4
```

That single rule is the whole algorithm. Two facts support it:

- A product of an m-digit and an n-digit number has `m + n` or `m + n − 1` digits, so the array never overflows
  and at most one leading zero must be removed.
- A cell never exceeds what one `int` holds: digit × digit ≤ 81, plus what is already there.

This is the *schoolbook* method, O(m·n). Faster methods exist for very long numbers (Karatsuba O(n^1.585),
FFT-based O(n log n)); they start from the same "polynomial with digit coefficients" view: multiplying numbers is
multiplying polynomials in x = 10 and then carrying.

## Approaches

### 1. Collect digit products by position, then carry

Two nested loops from the low digits; each product is added to cell `i + j + 1` and its carry pushed to `i + j`.

**Complexity.** Time O(m·n), space O(m + n).

**Choose it when** asked this question.

<!-- code: position_products -->

### 2. School method: one shifted row per digit, added up

For each digit of the second number, build the row "first number × digit" with trailing zeros, and add the rows
with string addition (problem 415).

**Complexity.** O(n · (m + n)): each of the n rows is added to a running total about m + n digits long. That is O(m · n) when num2 is the shorter number, but slower when num2 is much longer.

**Choose it when** you want code that mirrors the written method, or already have the string adder.

<!-- code: add_shifted_rows -->

## The general form

*Arithmetic on numbers too long for a machine word, digit by digit with a carry:*

- 2 Add Two Numbers, 67 Add Binary, 415 Add Strings, 989 Add to Array-Form: addition.
- 43 Multiply Strings: this grid of products; the same index rule multiplies polynomials and computes
  convolutions.
- 66 Plus One, 369 Plus One Linked List: a single carry.
- 50 Pow(x, n) with big results, factorial digits (172 counts trailing zeros without computing it).

## Edge cases

- A factor of 0 (the result is "0", not "000").
- Results with and without the top digit (`99 × 99 = 9801`, `10 × 10 = 100`).
- Operands of very different lengths.

## Related problems

- 415 Add Strings, 67 Add Binary, 2 Add Two Numbers, 66 Plus One.
