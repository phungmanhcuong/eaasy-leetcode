## The task

For each `i`, the **first `i + 1` letters** of `s` are shifted forward `shifts[i]` times (with `z` wrapping to
`a`). Return the string after all shifts.

## Background

**How often is each letter shifted?** Operation `j` affects the letters at positions `0 … j`. So the letter at
position `i` is affected by every operation `j ≥ i`:

```text
total shift of letter i = shifts[i] + shifts[i + 1] + … + shifts[n − 1]          (a suffix sum)
```

Applying the operations one at a time costs O(n²); computing the suffix sums costs O(n). Accumulating **from
the right** yields each suffix sum just when it is needed.

**Modular arithmetic.**

- Only the shift modulo 26 matters. The raw sums reach 10⁵ · 10⁹ = 10¹⁴: reduce the running sum at every
  step (`(total + shifts[i]) % 26`) to stay in 32 bits.
- Shifting a letter: `'a' + (c − 'a' + total) % 26`: map to 0-25, add, wrap, map back (the Caesar cipher).

**The pattern: each update touches a prefix (or a range); the final value of a cell is the sum of the updates
covering it.** Prefix updates → suffix sums; arbitrary ranges → a **difference array** and a prefix sum
(370 range addition, 1109, 2381 Shifting Letters II, where the ranges are arbitrary and have directions).

## Approaches

### 1. Letter i is shifted by the sum of shifts[i..]; accumulate that sum from the right, modulo 26

**Complexity.** O(n) time, O(n) for the output.

<!-- code: suffix_shift_sum -->

## The general form

*Many range updates, one final read: accumulate the updates instead of applying them.*

- 848 Shifting Letters (prefix updates → suffix sum).
- 2381 Shifting Letters II, 370 Range Addition, 1109 Corporate Flight Bookings (difference array).
- 1094 Car Pooling, 253 Meeting Rooms II.
- 1854 Maximum Population Year.
- 307 Range Sum Query - Mutable (when reads and updates interleave: Fenwick tree).

## Edge cases

- Wrap-around past `z`.
- Shifts that are multiples of 26.
- Very large shifts (overflow of the sum without the modulo).

## Related problems

- 2381 Shifting Letters II, 370 Range Addition, 1109, 1844 Replace All Digits with Characters.
