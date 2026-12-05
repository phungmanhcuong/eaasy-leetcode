## The task

`customers[i]` people enter the shop in minute `i`; they are satisfied unless the owner is grumpy that
minute (`grumpy[i] = 1`). Once, the owner can stay calm for `minutes` **consecutive** minutes. Return the
maximum number of satisfied customers.

## Background

**Split the total into a fixed part and a choice.**

- **Fixed:** customers of the minutes where the owner is not grumpy are satisfied anyway.
- **Choice:** the technique converts the *lost* customers inside one window of length `minutes`. Its value
  for a window is the sum of `customers[i]` over the grumpy minutes inside it.

```text
answer = Σ customers[i] (grumpy[i] = 0)  +  max over windows of Σ customers[i] (grumpy[i] = 1, i in window)
```

**Fixed-size sliding window.** Maintain the window sum: add the entering element, subtract the one that
left `minutes` steps ago. One pass, O(1) memory.

**Template for a fixed window of length `k`:**

```text
for i in range(n):
    add a[i]
    if i >= k: remove a[i − k]
    if i >= k − 1: use the window
```

(Here the window value is non-negative and grows with size, so using partial windows at the start is
harmless.)

**Same decomposition "what you get anyway + best gain from one operation":** 1423 (maximum points from
cards: total minus a middle window), 2379 (minimum recolours), 1151, 643 (maximum average subarray).

## Approaches

### 1. Customers already satisfied, plus the window of the given length that recovers the most grumpy-minute customers

**Complexity.** O(n) time, O(1) space.

<!-- code: base_plus_best_window -->

## The general form

*One window operation: baseline + maximum gain over all windows of fixed length.*

- 1052 Grumpy Bookstore Owner.
- 643 Maximum Average Subarray I, 1343 (plain fixed windows).
- 1423 Maximum Points You Can Obtain from Cards.
- 2379 Minimum Recolors to Get K Consecutive Black Blocks.
- 1004 Max Consecutive Ones III (variable window with a budget).

## Edge cases

- Never grumpy (the technique gains nothing).
- Always grumpy (the best window alone).
- A window as long as the day.
- The best window at the very end.

## Related problems

- 643, 1423, 1004.
