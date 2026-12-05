## The task

Given a positive 32-bit integer `n`, return the **smallest integer greater than `n`** that has exactly the same
digits, or −1 if there is none or it does not fit in a signed 32-bit integer.

## Background

**This is "next permutation" on the digits** ([problem 31](../0031-next-permutation/README.md)). The numbers
with the same digits as `n`, in increasing order, are the permutations of its digits in dictionary order; the
answer is the next one.

**The algorithm, in three steps.**

1. **Find the pivot:** scanning from the right, the first position `i` with `d[i] < d[i+1]`. Everything to its
   right is non-increasing, i.e. already the largest arrangement of those digits; so the change must happen at
   `i`. If no such position exists, the digits are in descending order and `n` is already the largest: −1.
2. **Raise the pivot as little as possible:** swap `d[i]` with the **smallest digit to its right that is
   larger** than it (the rightmost one larger than `d[i]`, because the suffix is non-increasing).
3. **Minimise the rest:** the suffix is still non-increasing after the swap; **reverse** it to make it
   non-decreasing, the smallest arrangement.

```text
5 3 4 9 7 6   →  pivot 4, swap with 6  →  5 3 6 9 7 4  →  reverse the tail  →  5 3 6 4 7 9
```

**The comparisons with equal digits** must be `>=` in step 1 and `<=` in step 2; otherwise repeated digits
(`11`, `12443322`) produce an equal number or a wrong one.

**The 32-bit check.** The next permutation of a 10-digit number may exceed 2³¹ − 1
(`1999999999 → 9199999999`). Build the result in a 64-bit integer and compare.

## Approaches

### 1. Next permutation of the digits, then check the 32-bit range

**Complexity.** O(d) for `d` digits (at most 10).

<!-- code: next_permutation_digits -->

## The general form

*Step to the next arrangement in dictionary order:*

- 31 Next Permutation (the algorithm).
- 556 Next Greater Element III (applied to digits, with a range check).
- 1850 Minimum Adjacent Swaps to Reach the Kth Smallest Number (apply it k times, then count swaps).
- 2417 / 738 Monotone Increasing Digits (largest number below with a digit property: a similar "find the pivot,
  fix the tail" shape).
- 60 Permutation Sequence (jump directly to the k-th permutation).

## Edge cases

- A single digit; all digits equal; digits in descending order (−1).
- Repeated digits around the pivot.
- A result above 2³¹ − 1.
- Trailing zeros (`120 → 201`).

## Related problems

- 31 Next Permutation, 496 Next Greater Element I, 503 Next Greater Element II, 1850.
