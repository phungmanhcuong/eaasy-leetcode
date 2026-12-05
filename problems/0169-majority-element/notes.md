## The task

An array has a *majority element*: a value that appears more than ⌊n/2⌋ times. Find it. The follow-up asks for
linear time and constant extra memory.

## Background

**Boyer-Moore voting: cancel in pairs.** Remove two **different** elements from the array. The majority value
loses at most one copy, and the array shrinks by two, so it is still the majority of what remains. Repeat until
only copies of one value are left: that value is the answer.

The algorithm performs this cancellation in one pass without removing anything. It keeps a `candidate` and a
`count` of its copies "in hand". A new element equal to the candidate adds a copy; a different one cancels a
copy. When the count is zero, everything seen so far has been cancelled in pairs of different values, and the
next element becomes the candidate.

**Why the final candidate is right.** Each cancellation pairs two different values, so at most one of them is the
majority value. The majority value has more copies than all other values together; it cannot all be cancelled.
What survives at the end is therefore the majority value.

**What the algorithm does not do.** It does not *check* that a majority exists. If none exists, it still returns
some candidate. When existence is not guaranteed, add a second pass that counts the candidate (229 Majority
Element II needs that pass).

**Other views.**

- **Counting** with a hash map: O(n) memory, and it finds any frequency.
- **Order statistics.** In sorted order, a value occupying more than half of the positions must occupy the
  middle position. So the majority element is the **median**; sorting finds it in O(n log n), quickselect in O(n)
  expected time.
- **Bits.** The majority element's bit at each position is the majority bit at that position: count each bit
  (compare problem 137).

## Approaches

### 1. Boyer-Moore voting: cancel pairs of different values

**Complexity.** Time O(n), space O(1).

**Choose it when** the follow-up is asked; say that a verification pass is needed when a majority is not
guaranteed.

<!-- code: boyer_moore -->

### 2. Count with a hash map

**Complexity.** Time O(n), space O(n).

**Choose it when** in doubt: obviously correct, and it extends to "most frequent", "top k" and "more than n/k".

<!-- code: hash_map -->

### 3. Sort and take the middle

**Complexity.** O(n log n) time.

**Choose it when** two lines are wanted.

<!-- code: sort_middle -->

## The general form

*Find elements that occur more than n/k times with k − 1 counters* (the Misra-Gries summary):

- k = 2: this problem, one candidate.
- k = 3: 229 Majority Element II, two candidates, plus a verifying pass.
- General k: at most `k − 1` candidates; when a new value arrives and all counters are in use, decrement every
  counter (cancel k different values at once). It is the basis of "heavy hitters" in data streams.
- 1150 Check If a Number Is Majority Element in a Sorted Array, 1157 Online Majority Element In Subarray:
  variations with sorted input or range queries.

## Edge cases

- A single element.
- The count dropping to zero several times before the majority takes over.
- A bare majority (⌊n/2⌋ + 1 copies).

## Related problems

- 229 Majority Element II, 347 Top K Frequent Elements, 215 Kth Largest Element in an Array, 136 Single Number.
