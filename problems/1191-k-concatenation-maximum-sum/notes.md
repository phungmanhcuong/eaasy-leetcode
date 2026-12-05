## The task

Concatenate `k` copies of `arr` (`k` up to 10⁵, `|arr|` up to 10⁵) and return the maximum subarray sum of
the result, where the **empty subarray (sum 0) is allowed**, modulo 10⁹ + 7.

## Background

**The big array has 10¹⁰ elements: reason about its structure.** A subarray of the concatenation is one of

1. a subarray inside a **single copy**;
2. a **suffix** of one copy, then some **whole copies**, then a **prefix** of a later copy.

For shape 2 the whole copies in the middle each contribute `total = sum(arr)`:

- if `total > 0`, take all `k − 2` of them;
- otherwise take none (the suffix and the prefix come from adjacent copies).

```text
answer = max( bestInside,  bestSuffix + bestPrefix + (k − 2) · max(total, 0) )          (k ≥ 2)
```

**Shortcut: Kadane on two copies.** The best subarray of `arr + arr` already covers "inside one copy" and
"suffix + prefix". If `total > 0` and `k > 2`, inserting `k − 2` more copies in the middle of that subarray
adds `(k − 2) · total`. (When `total > 0` the best two-copy subarray can be taken to cross the boundary, so
the insertion is legitimate.)

**Modulo only at the end.** Maxima cannot be compared after reduction: keep exact 64-bit values (the
largest is about 10⁵ · 10⁵ · 10⁴ = 10¹⁴) and reduce the final answer.

**Periodic and circular arrays** (see [problem 918](../0918-maximum-sum-circular-subarray/README.md)): two
copies are enough to see every wrap-around pattern; more copies only add multiples of the total.

## Approaches

### 1. Best subarray of two copies; if the array sum is positive, add it for each of the remaining k - 2 copies

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_copies_plus_middle -->

### 2. max(best inside one copy, best suffix + best prefix + (k - 2) * max(total, 0))

**Complexity.** O(n) time, O(1) space.

**Choose it when** the decomposition should be explicit.

<!-- code: prefix_suffix_decomposition -->

## The general form

*Maximum subarray on a repeated or circular array: one copy, the wrap (suffix + prefix), and whole copies
weighted by the total.*

- 1191 K-Concatenation Maximum Sum.
- 918 Maximum Sum Circular Subarray.
- 53 Maximum Subarray.
- 1186 Maximum Subarray Sum with One Deletion.

## Edge cases

- All negative (0: the empty subarray).
- `k = 1` (plain Kadane).
- Negative total with a profitable wrap (suffix + prefix only).
- Results beyond 32 bits (the modulus).

## Related problems

- 918, 53 Maximum Subarray, 1186.
