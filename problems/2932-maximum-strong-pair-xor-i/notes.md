## The task

A pair `(x, y)` is *strong* if `|x − y| ≤ min(x, y)`. A number may pair with itself. Return the largest `x XOR y` over strong pairs.

## Background

**The array is tiny** (at most 50 numbers), so try every pair. For the big version, see
[problem 2935](../2935-maximum-strong-pair-xor-ii/README.md).

## Approaches

### 1. The array is tiny, so try every pair (also a number with itself); keep the biggest XOR among pairs with |x - y| <= min(x, y)

**Complexity.** O(n²).

<!-- code: all_pairs -->

## The general form

*Small input: try every pair.*

- 2932 Maximum Strong Pair XOR I.
- 2935 Maximum Strong Pair XOR II.

## Edge cases

- No strong pair except a number with itself (XOR 0).

## Related problems

- 2935.
