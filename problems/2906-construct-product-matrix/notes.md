## The task

For every cell, return the product of all **other** cells, modulo 12345.

## Background

**No division.** 12345 is not prime, so we cannot divide by a cell's value. Instead, read the grid as one long list. Each answer
is:

- (the product of everything before the cell) × (the product of everything after it).

One pass from the front builds the first part. One pass from the back multiplies in the second part. This is the same idea as
[problem 238](../0238-product-of-array-except-self/README.md).

## Approaches

### 1. Read the grid as one long list; each answer is (product of everything before it) times (product of everything after it), all modulo 12345; two passes build both

**Complexity.** O(n · m).

<!-- code: before_and_after -->

## The general form

See [problem 238](../0238-product-of-array-except-self/README.md): "everything except this one" without division: products
before and after.

- 2906 Construct Product Matrix.
- 238 Product of Array Except Self.

## Edge cases

- A cell equal to 12345 (it makes the other answers 0).

## Related problems

- 238.
