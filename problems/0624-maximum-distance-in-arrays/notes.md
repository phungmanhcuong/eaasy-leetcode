## The task

`m` arrays are given, each **sorted in ascending order**. Pick one number from each of **two different**
arrays; return the largest possible absolute difference.

## Background

**Only the ends matter.** Each array is sorted, so its smallest value is the first element and its largest the
last. A maximal difference always uses a minimum of one array and a maximum of another.

**The trap: global minimum minus global maximum.** The overall smallest and largest numbers may sit in the
**same** array, and the two picks must come from different arrays (`[[1, 5], [3, 4]]`: 5 − 1 is not allowed;
the answer is 4 − 1 = 3).

**The one-pass cure: pair each array with the ones before it.** Process the arrays in order, keeping

```text
minSoFar = smallest first element among the arrays already seen
maxSoFar = largest last element among the arrays already seen
```

For the current array, the best pairs with earlier arrays are `last − minSoFar` and `maxSoFar − first`. Update
the answer **first**, then fold the current array into the running extremes. Because the running values come
only from *earlier* arrays, the two numbers are automatically from different arrays, and every pair of arrays
`(i, j)` with `i < j` is considered when `j` is processed.

**The pattern: "best pair with different indices" in one pass.** Use the current element together with a
summary of the previous ones, updating the summary afterwards. It is the skeleton of problem 121 (best time to
buy and sell stock: `price − minSoFar`), 1014 (best sightseeing pair), 2016 and many "i < j" maximisation
problems.

An alternative tracks the two smallest minima and the two largest maxima with their array indices and combines
them avoiding equal indices; the ordering trick is simpler.

## Approaches

### 1. Keep the smallest first element and the largest last element seen in earlier arrays

**Complexity.** O(m) time for `m` arrays, O(1) space.

**Choose it when** asked this question.

<!-- code: running_min_max -->

### 2. Compare the ends of every pair of arrays

**Complexity.** O(m²): too slow for m = 10⁵ (marked slow); the reference for the tests.

<!-- code: all_pairs_of_arrays -->

## The general form

*Maximise f(i, j) over i < j with a running summary of the earlier elements:*

| Problem | Summary kept | Combined with the current element |
|---|---|---|
| 121 Best Time to Buy and Sell Stock | minimum price so far | price − min |
| 624 Maximum Distance in Arrays | min of firsts, max of lasts | last − min, max − first |
| 1014 Best Sightseeing Pair | max of values[i] + i | + values[j] − j |
| 2016 Maximum Difference Between Increasing Elements | minimum so far | value − min |
| 1131 / 1330-style expressions with absolute values | extremes of each sign combination | |

## Edge cases

- The global minimum and maximum in the same array.
- Arrays with a single element.
- Negative numbers.
- All arrays identical.

## Related problems

- 121 Best Time to Buy and Sell Stock, 1014 Best Sightseeing Pair, 2016, 632 Smallest Range Covering Elements
  from K Lists.
