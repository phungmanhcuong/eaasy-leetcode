## The task

Arrange a list of non-negative integers so that, written one after another, they form the largest possible
number. Return it as a string.

## Background

**Neither numeric nor dictionary order works.** Numerically `30 > 3`, but `3|30 = 330 > 303 = 30|3`. Comparing
as text, `"3" < "30"` (a prefix is smaller), which gives the wrong order too; `"9" > "98"` happens to be right.
No padding rule fixes all cases (`12` against `121`, `432` against `43243`).

**Define the order by the thing being optimised.** For two pieces `a` and `b` there are only two ways to place
them next to each other. Put `a` first exactly when

```text
a + b  >  b + a          (as strings of equal length, so text comparison = numeric comparison)
```

Then sort the whole list with this comparison and concatenate.

**Why sorting by a pairwise rule gives the global optimum (exchange argument).** Take any arrangement that is
not sorted by the rule: somewhere two *adjacent* pieces `x, y` satisfy `y + x > x + y`. Swapping them changes
only that stretch of the text and makes the whole number larger. So the best arrangement has no such adjacent
pair, which means it is sorted by the rule. This "swap adjacent elements and show it never hurts" proof is the
standard tool for greedy scheduling and ordering problems.

**Is the rule a valid order?** A sort needs a transitive comparison. It is: reading a digit string `s` as a
number, `a + b > b + a` is equivalent to comparing `a / (10^|a| − 1)` with `b / (10^|b| − 1)`, i.e. the infinite
repetitions `aaaa…` and `bbbb…`. Comparing by a single real key is always transitive.

**The zero case.** For `[0, 0]` the concatenation is `"00"`; the number is `0`. After sorting, if the first
(largest) piece is `"0"`, every piece is `"0"`: return `"0"`.

## Approaches

### 1. Sort the numbers as strings by comparing a+b with b+a

**Complexity.** O(n log n) comparisons, each on strings of at most 20 characters. O(n) memory.

> [!NOTE]
> Java: `(b + a).compareTo(a + b)` sorts in descending order of the rule. Python has no comparator argument for
> `sort`; `functools.cmp_to_key` wraps a two-argument comparison into a key.

<!-- code: sort_by_concatenation -->

## The general form

*Order items by a pairwise rule derived from the objective, and justify it by an exchange argument:*

- 179 Largest Number; 2165-style "smallest number" variants (reverse the rule, mind leading zeros).
- Scheduling: shortest processing time first, Smith's rule (weight / time), 1665 Minimum Initial Energy to
  Finish Tasks (sort by `minimum − actual`), 630 Course Schedule III.
- 406 Queue Reconstruction by Height, 1029 Two City Scheduling (sort by a difference).
- 853 Car Fleet, 452 Minimum Number of Arrows: sort by one coordinate, then one greedy pass.

When a pairwise rule is proposed, check that it is transitive; a non-transitive comparator makes sorting
meaningless (and can crash library sorts).

## Edge cases

- All zeros (the result is "0").
- One piece is a prefix of another (`12` and `121`; `432` and `43243`).
- Equal pieces.
- A single number.

## Related problems

- 2165 Smallest Value of the Rearranged Number, 1665 Minimum Initial Energy to Finish Tasks, 406 Queue
  Reconstruction by Height, 56 Merge Intervals.
