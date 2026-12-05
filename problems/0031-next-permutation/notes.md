## The task

Rearrange an array of numbers into the next arrangement in dictionary order, in place and with O(1) extra memory.
If the array is already the last arrangement (falling order), wrap around to the first (rising order).

## Background

**Dictionary order on permutations** works like counting. To get the *next* number you change the lowest digit
that can still go up and reset everything to its right to the smallest value. For permutations:

```text
1 2 3 6 5 4          the tail 6 5 4 is falling: it is already the largest arrangement of {4, 5, 6}
    ^ pivot          3 is the last value that can still be increased
1 2 4 6 5 3          swap the pivot with the smallest tail value larger than it (4)
1 2 4 3 5 6          reset the tail to its smallest arrangement (rising order)
```

Three facts make each step cheap:

1. **A falling suffix cannot be increased.** So the change must happen just left of the longest falling suffix:
   the pivot is the last index `i` with `nums[i] < nums[i+1]`.
2. **The pivot must grow by as little as possible:** swap it with the smallest value in the suffix that is still
   larger. Because the suffix is falling, that is the **rightmost** value larger than the pivot.
3. **After the swap the suffix is still falling**, so its smallest arrangement is obtained by reversing it: O(n),
   no sort needed.

If no pivot exists the whole array is falling (the last permutation), and step 3 alone turns it into the first.

**Duplicates.** The comparisons use `>=` when looking for the pivot and `<=` when looking for the swap partner.
With strict comparisons, equal values make the scan stop too early (`[1, 5, 1]`) or pick a partner that does not
increase the pivot.

## Approaches

### 1. Find the pivot, swap, reverse the tail

There is one algorithm for this problem; it is the one used by C++ `std::next_permutation`.

**Complexity.** At most three passes over the suffix: O(n) time, O(1) space.

<!-- code: pivot_swap_reverse -->

## The general form

*Step to the next object in dictionary order without listing all objects:* find the rightmost place that can
still be increased, increase it minimally, reset everything after it to the minimum.

- **Next permutation (31), previous permutation (1053 variant):** as above, comparisons mirrored for "previous".
- **Next greater number with the same digits (556), next palindrome with the same digits (1842):** the same code
  on digits.
- **All permutations in order (46, 47):** start sorted and apply this step until it wraps; duplicates are handled
  for free.
- **Next combination, next subset of size k:** the same three-step idea on index sets.
- **k-th permutation directly (60):** not by stepping k times, but with factorials (the factorial number system).

## Edge cases

- Already the last arrangement (wraps to sorted order); one element.
- Duplicates in the suffix and duplicates equal to the pivot.
- A pivot at index 0.

## Related problems

- 46 Permutations, 47 Permutations II, 60 Permutation Sequence, 556 Next Greater Element III.
