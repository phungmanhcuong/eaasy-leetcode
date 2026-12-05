## The task

An array of `n + 1` integers holds values from 1 to `n`. Exactly one value is repeated (two or more times).
Find it **without modifying the array** and with **constant extra memory**. The follow-up asks for linear time.

## Background

The two restrictions rule out the easy answers: sorting or marking cells (they modify the array) and a hash set
(O(n) memory). Three ideas remain, each a technique in its own right.

**1. Pigeonhole + binary search on the value.** For a threshold `m`, count how many array elements are `≤ m`.
Without a duplicate in `1 … m` the count would be at most `m`. If the count is **larger than `m`**, more than
`m` numbers are squeezed into `m` values: the duplicate is in `1 … m`. The predicate "count(≤ m) > m" is
monotone in `m` (false below the duplicate, true from it on, even when the duplicate replaces several other
values), so binary search over the **values** 1 … n finds it. O(n log n) time, O(1) memory, array untouched.
Binary search on the answer (problem 69) with a counting pass as the test.

**2. The array as a linked structure: cycle detection.** Read the array as a function `f(i) = nums[i]` from
indices 0 … n to values 1 … n, and follow it from index 0: `0 → nums[0] → nums[nums[0]] → …`

- Index 0 is never a value, so nothing points back to it: the walk starts on a **tail**.
- The duplicated value `d` is the target of **two different indices**: two arrows lead into node `d`. On the path
  from 0, the first node reached twice is therefore entered once from the tail and once from the cycle: `d` is
  the **entrance of the cycle**.

Finding the entrance of a cycle in O(1) memory is problem 142: Floyd's two phases. O(n) time, O(1) memory, no
modification. Seeing an array of indices as a functional graph is the general idea (565 Array Nesting, 457
Circular Array Loop, 2360 Longest Cycle in a Graph).

**3. Bit by bit.** For each bit position, count the array elements with that bit set and compare with the count
among `1 … n`. Where the array has more, the duplicate has that bit. (It works even when the duplicate replaces
other values, by a counting argument.) O(n log n).

## Approaches

### 1. Floyd's cycle detection on i → nums[i]

**Complexity.** O(n) time, O(1) space.

**Choose it when** the follow-up is asked; explain why the duplicate is the cycle's entrance.

<!-- code: floyd -->

### 2. Binary search on the value, counting how many numbers are ≤ mid

**Complexity.** O(n log n) time, O(1) space.

**Choose it when** you want the solution that can be derived from the pigeonhole principle alone.

<!-- code: binary_search_count -->

### 3. Compare bit counts with the counts of 1..n

**Complexity.** O(n log n) time, O(1) space.

**Choose it when** showing an alternative; it is rarely the first choice.

<!-- code: bit_counting -->

## The general form

See the tables in problems 141 (iterating a function) and 268 (values drawn from the index range). Which tool
fits depends on the permissions:

| Allowed | Tool |
|---|---|
| modify the array | mark by sign or cyclic sort (442, 448, 41) |
| extra memory | hash set (217) |
| neither | cycle detection, or binary search on the value (287) |

## Edge cases

- The duplicate occurs more than twice (other values are then missing).
- The duplicate is 1 or `n`.
- The smallest array `[1, 1]`.
- A self-loop (`nums[d] = d`).

## Related problems

- 142 Linked List Cycle II, 268 Missing Number, 442 Find All Duplicates in an Array, 41 First Missing Positive.
