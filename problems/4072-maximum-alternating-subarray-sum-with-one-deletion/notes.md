## The task

You may delete one element. Then choose a subarray; its alternating sum adds the elements at even positions and subtracts those at odd positions
(counting from its start). Return the largest possible alternating sum.

## Background

**Kadane with signs.** For subarrays ending at the current element, keep the best sum when the element is added and when it is subtracted. An added
element follows a subtracted one, and the other way round.

**One deletion.** A deletion only matters inside the chosen subarray. Deleting the element just before the current one links the current element
straight to the one two places back, with the sign that one's position calls for. So keep two more states ("a deletion was used") and remember the
no-deletion states from one element earlier.

## Approaches

### 1. Keep, for subarrays ending at i, the best alternating sum with nums[i] added or subtracted, with or without a deletion used; a deletion of nums[i - 1] links i straight to i - 2 with the opposite sign

**Complexity.** O(n).

<!-- code: sign_and_deletion_states -->

## The general form

*Maximum subarray with one deletion: Kadane with a "deletion used" flag and a link to two steps back.*

- 4072 Maximum Alternating Subarray Sum with One Deletion.
- 1186 Maximum Subarray Sum with One Deletion.

## Edge cases

- One number (nothing to delete: it is the answer).

## Related problems

- 1186, 2036.
