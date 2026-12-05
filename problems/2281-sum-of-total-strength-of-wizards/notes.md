## The task

The total strength of a group of neighbouring wizards is (the weakest strength in the group) × (the sum of their
strengths). Return the sum over all groups, modulo 10⁹ + 7.

## Background

**Count by the weakest wizard.** As in [problem 907](../0907-sum-of-subarray-minimums/README.md), a monotonic stack finds
for each wizard `i` the stretch where it is the weakest: from just after the nearest weaker wizard on the left (`l`) to
just before the nearest weaker-or-equal one on the right (`r`). Using "strictly" on one side and "or equal" on the other
counts each group once when strengths repeat.

**The sums of all those groups.** A group `[a, b]` sums to `prefix[b + 1] − prefix[a]`. Adding this over all `a` in
`(l, i]` and `b` in `[i, r)` splits into two parts, and each part is a range of prefix sums. A second layer of prefix sums
(`pp`) turns each part into one subtraction:

```text
total for i = (i - l) · (pp[r + 1] - pp[i + 1])  -  (r - i) · (pp[i + 1] - pp[l + 1])
```

Multiply by `strength[i]` and add up.

## Approaches

### 1. For each wizard as the weakest, a monotonic stack finds how far the subarray can reach on each side; the sum of all those subarray sums comes from prefix sums of prefix sums; add strength * that sum

**Complexity.** O(n).

<!-- code: min_contribution -->

## The general form

See [problem 907](../0907-sum-of-subarray-minimums/README.md): each number's contribution as the minimum; prefix sums of
prefix sums add up all subarray sums in a range.

- 2281 Sum of Total Strength of Wizards.
- 907 Sum of Subarray Minimums.
- 1856 Maximum Subarray Min-Product.

## Edge cases

- Equal strengths (count each group once).
- One wizard.

## Related problems

- 907, 1856.
