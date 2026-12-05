## The task

Return the largest number that is at most `n` and whose digits are **monotone increasing** (each digit is ≤ the
next one).

## Background

**"Largest number ≤ n with a digit property": keep the longest possible prefix of n, lower one digit, then
maximise the rest.** For a monotone result, "maximise the rest" means filling with 9s.

**Where to lower.** Find a descent `d[i−1] > d[i]`. The number cannot be kept as it is; the digit `d[i−1]`
must go down by one, after which everything to its right becomes 9. But lowering `d[i−1]` may create a new
descent with `d[i−2]` (think of `332`: lowering the second 3 gives `32…`, still descending), so the fix must
**cascade to the left**.

**Scanning from the right handles the cascade in one pass.**

```text
for i from the last digit down to 1:
    if d[i−1] > d[i]:   d[i−1] −= 1;   nines = i          (remember the leftmost such position)
fill d[nines …] with 9
```

After a decrement, the comparison at the next step (`d[i−2]` against the lowered `d[i−1]`) detects any new
descent. Examples: `332 → 329 → 299`; `1332 → 1299`; `100 → 099 = 99`.

**The constructive alternative.** Build the answer digit by digit from the left: at each position choose the
largest digit `x` such that the number formed by the digits so far followed by `x` **repeated to the end** is
still ≤ `n` (repeating `x` is the smallest monotone completion). Adding the repunit `11…1` of the remaining
length raises the current and all later digits by one, which keeps the candidate monotone; do it while it
fits (and the digit stays ≤ 9), then shorten the repunit by one digit. For `n = 332`: `111, 222` fit, `333`
does not → then `+11`: `233, 244, …, 299` → `299`.

**The pattern.** The same "prefix, one decisive digit, extreme filler" structure answers 31 (next
permutation), 556, 902 and 1012-style digit problems, and is the reasoning behind digit DP.

## Approaches

### 1. Scan from the right: at every descent decrement the left digit and turn everything after it into 9

**Complexity.** O(d) for `d` digits.

**Choose it when** asked this question.

<!-- code: decrement_and_fill_nines -->

### 2. Build left to right: the largest digit whose repetition to the end still fits under n

**Complexity.** O(10·d).

**Choose it when** you prefer a construction whose correctness is immediate.

<!-- code: build_greedily -->

## The general form

*The extreme number with a digit property relative to n: common prefix, one changed digit, extreme tail.*

- 738 Monotone Increasing Digits (lower a digit, fill 9s).
- 31 Next Permutation, 556 Next Greater Element III (raise a digit, sort the tail ascending).
- 402 Remove K Digits (monotonic stack over digits).
- 670 Maximum Swap.
- 902 Numbers At Most N Given Digit Set, 2999 (counting instead of maximising: digit DP).

## Edge cases

- Already monotone (unchanged), including equal digits.
- A decrement that cascades over a plateau (`332`, `668841`).
- Powers of ten (`100 → 99`: a leading zero disappears).
- A single digit and 0.

## Related problems

- 402 Remove K Digits, 31 Next Permutation, 670 Maximum Swap, 902.
