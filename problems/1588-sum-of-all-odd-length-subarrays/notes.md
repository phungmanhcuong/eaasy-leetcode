## The task

Return the sum of all odd-length subarrays (add up every element of every subarray of length 1, 3, 5, …).

## Background

**Count how often each element is used.** Element `i` is in every subarray that starts at or before `i` and
ends at or after `i`: `(i + 1) · (n − i)` subarrays.

**How many of those have odd length?** Exactly half, rounded up: `((i + 1) · (n − i) + 1) / 2`. (Pair the
start choices and end choices by whether they are an even or odd distance from `i`; the odd-length subarrays
are those where both distances are even or both are odd, which works out to that number.)

So the answer is the sum of `arr[i] × that count`. O(n), instead of summing every subarray.

**The same "contribution" trick** appears in 907 (sum of subarray minimums) and 2104.

## Approaches

### 1. Element i lies in (i + 1) * (n - i) subarrays, about half of them of odd length: ((i + 1) * (n - i) + 1) / 2; add value times that count

**Complexity.** O(n) time, O(1) space.

<!-- code: contribution -->

## The general form

*Sum over all subarrays: count how many subarrays use each element.*

- 1588 Sum of All Odd Length Subarrays.
- 907 Sum of Subarray Minimums.
- 2104 Sum of Subarray Ranges.

## Edge cases

- One element.
- Two elements (only the single ones count).

## Related problems

- 907, 2104.
