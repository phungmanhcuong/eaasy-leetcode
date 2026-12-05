## The task

Return a permutation of `1 … n` that is *beautiful*: for no `i < k < j` is `2 · a[k] = a[i] + a[j]` (no
element is the average of an element before it and an element after it). Any valid permutation is accepted.

## Background

**Two observations make a construction possible.**

**1. Parity blocks cannot interact.** If `a[i]` is odd and `a[j]` is even, `a[i] + a[j]` is odd and can never
equal `2 · a[k]`. So if all **odd** numbers are placed before all **even** numbers, no forbidden triple can
have its ends in different blocks; only triples inside one block matter.

**2. The property survives affine maps.** If `(x, y, z)` is not an arithmetic triple, neither is
`(a·x + b, a·y + b, a·z + b)`:

```text
2(a·y + b) = (a·x + b) + (a·z + b)   ⇔   2y = x + z
```

So from a beautiful arrangement `B` of `1 … m`:

- `2x − 1` for `x` in `B` is a beautiful arrangement of the odd numbers `1, 3, …, 2m − 1`;
- `2x` for `x` in `B` is a beautiful arrangement of the even numbers `2, 4, …, 2m`.

**Divide and conquer.**

```text
beautiful(n) = [2x − 1 for x in beautiful(⌈n/2⌉)] + [2x for x in beautiful(⌊n/2⌋)]        beautiful(1) = [1]
```

**Bottom-up variant.** Start from `[1]` and repeatedly apply both maps, dropping values above `n`: deleting
elements from a beautiful array keeps it beautiful (a forbidden triple in the remainder would have been one
before).

**Checking.** The tests verify the permutation and the absence of any triple directly (the expected arrays in
the case file are only samples).

**Takeaway.** *Find an invariant that separates the problem into independent halves (parity), and a
transformation that maps a solved instance onto each half.* The same design solves 667 (beautiful arrangement
II) and, in spirit, Gray codes (89) and bit-reversal permutations: the result here for `n = 2^k` is the
bit-reversal order.

## Approaches

### 1. Build from a beautiful array of half the size: its values mapped to odd numbers, followed by its values mapped to even numbers

**Complexity.** O(n log n) time with memoised sizes.

**Choose it when** asked this question.

<!-- code: odds_then_evens -->

### 2. Grow [1] by repeatedly mapping to 2x - 1 and 2x, dropping values above n

**Complexity.** O(n) total work (sizes double).

<!-- code: grow_iteratively -->

## The general form

*Constructive permutations by divide and conquer or by a recursive doubling rule:*

- 932 Beautiful Array (odd block, even block).
- 89 Gray Code (reflect and prefix).
- 667 Beautiful Arrangement II (alternate ends).
- 526 Beautiful Arrangement (counting by backtracking).
- 1238 Circular Permutation in Binary Representation.

## Edge cases

- `n = 1`, `n = 2`.
- Odd `n` (the odd block is one longer).
- Powers of two (the bit-reversal order).

## Related problems

- 89 Gray Code, 667 Beautiful Arrangement II, 526.
