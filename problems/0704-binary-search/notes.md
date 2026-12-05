## The task

Search a sorted array of distinct integers for `target`; return its index or −1. The algorithm must run in
O(log n).

## Background

Binary search is short and famously easy to get subtly wrong. The cure is to fix an **invariant** (what the
interval means) and derive every line from it.

**Template A: closed interval `[lo, hi]`.** *Invariant: if the target is present, its index is in
`[lo, hi]`.*

```text
lo = 0, hi = n − 1
while lo <= hi:                         (the interval is non-empty)
    mid = lo + (hi − lo) / 2
    nums[mid] == target → return mid
    nums[mid] <  target → lo = mid + 1  (mid is excluded: it is not the target)
    else                → hi = mid − 1
return −1                               (the interval became empty)
```

**Template B: lower bound on the half-open interval `[lo, hi)`.** *Find the first index whose value is
`≥ target`.* Invariant: everything left of `lo` is `< target`, everything from `hi` on is `≥ target`.

```text
lo = 0, hi = n
while lo < hi:
    mid = lo + (hi − lo) / 2
    nums[mid] < target → lo = mid + 1
    else               → hi = mid       (mid might be the answer: keep it)
return lo                               (the insertion point; check nums[lo] == target for membership)
```

Template B never tests for equality inside the loop and returns a meaningful position even when the target is
absent. It is the form to generalise: *find the first index where a monotone predicate becomes true* (35, 34,
278, 875, 1011 …). `bisect_left` in Python and `Arrays.binarySearch` / `Collections.binarySearch` in Java are
library versions.

**The classic bugs.**

- `mid = (lo + hi) / 2` overflows in fixed-width arithmetic for large indices: use `lo + (hi − lo) / 2`.
- Mixing the templates (`hi = mid` with `lo <= hi`) loops forever on a one-element interval.
- In template B, rounding `mid` up while setting `lo = mid` (or down with `hi = mid − 1` unsupported) also
  loops; the pairing "`mid` rounds down, `lo = mid + 1`, `hi = mid`" always shrinks the interval.

**Why O(log n).** Each step halves the interval: at most ⌈log₂(n + 1)⌉ iterations: 14 for n = 10⁴, 30 for a
billion.

## Approaches

### 1. Classic search on the closed interval [lo, hi] with three-way comparison

**Complexity.** O(log n) time, O(1) space.

**Choose it when** an exact match is all that is needed.

<!-- code: closed_interval -->

### 2. Find the first position whose value is >= target (half-open interval), then check it

**Complexity.** O(log n) time, O(1) space.

**Choose it when** you want the template that extends to boundaries and to search on the answer.

<!-- code: lower_bound -->

## The general form

*Binary search = find the boundary of a monotone predicate.*

| Problem | Predicate that flips from false to true |
|---|---|
| 704 Binary Search, 35 Search Insert Position | `nums[i] ≥ target` |
| 34 First and Last Position | `nums[i] ≥ target` and `nums[i] > target` |
| 278 First Bad Version | `isBad(i)` |
| 69 Sqrt(x) | `i·i > x` |
| 875 Koko Eating Bananas, 1011 Ship Packages | "this speed / capacity is enough" |
| 33 / 153 Rotated arrays | which half is sorted |
| 668, 378, 719 | "at least k values are ≤ x" |

## Edge cases

- One element (found / not found).
- The target at index 0 or n − 1.
- A target smaller or larger than every element (the interval empties at an end; `lo` may equal `n`).

## Related problems

- 35 Search Insert Position, 34 Find First and Last Position, 278 First Bad Version, 33.
