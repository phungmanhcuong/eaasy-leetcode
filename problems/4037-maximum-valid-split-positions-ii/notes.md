## The task

Same as [4035](../4035-maximum-valid-split-positions-i/) with up to 10⁵ numbers: remove at most one element, then count the split positions where the
left part's gcd equals the right part's gcd; return the largest count.

## Background

**Both sides must equal the whole gcd.** Let `G` be the gcd of the whole (remaining) array. The gcd of the two sides together is `G`, so if the two
sides have equal gcds, both are `G`.

**The valid splits form a block.** Prefix gcds only shrink, so after some first position `a` they stay at `G`. Suffix gcds only shrink as the suffix
grows, so suffixes starting at or before some last position `b` have gcd `G`. A split after position `i` is valid exactly when `a ≤ i` and `i + 1 ≤ b`:
that is `b − a` splits.

**Every removal fast.** A sparse table gives the gcd of any range in O(1); leaving out one index just joins the two ranges around it. For each removal,
binary-search `a` and `b`.

## Approaches

### 1. A split is valid exactly when both sides have gcd equal to the gcd G of the whole array, so the valid splits are the positions between the first prefix that reaches G and the last suffix that keeps G; for each removal, find those two positions by binary search with O(1) range gcds from a sparse table

**Complexity.** O(n log n log V).

<!-- code: gcd_reach_search -->

## The general form

*Conditions like "left gcd = right gcd": reduce to "both equal the overall gcd", which is a range of positions.*

- 4037 Maximum Valid Split Positions II.
- 2584 Split the Array to Make Coprime Products.

## Edge cases

- Two numbers (removing one leaves no split).
- All numbers equal (every split works).

## Related problems

- 4035, 2584.
