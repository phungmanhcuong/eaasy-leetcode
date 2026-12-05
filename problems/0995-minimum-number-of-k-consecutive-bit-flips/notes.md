## The task

A *k-bit flip* inverts `k` **consecutive** bits. Return the minimum number of flips that turns a binary array
into all ones, or −1 if impossible.

## Background

**Three observations.**

1. Flipping the same window twice does nothing, and flips commute: a solution is a **set** of window start
   positions.
2. Look at the leftmost bit. Only the window starting at index 0 covers it, so whether that window is used is
   **forced** by the bit's value.
3. After deciding window 0, index 1 is covered only by windows 0 and 1; window 0 is decided, so window 1 is
   forced. And so on.

Hence a left-to-right greedy: at index `i`, if the bit **as currently flipped** is 0, a flip must start at
`i`. If the window does not fit (`i + k > n`), it is impossible. The solution is unique, hence minimal.

**Doing it in O(n).** Applying each flip literally costs O(n · k). Instead track how many flips currently
cover index `i` (only the parity matters):

- when a flip starts at `i`, mark it and toggle the parity;
- when the scan reaches `i`, the flip that started at `i − k` expires: toggle back.

The current bit is `nums[i] XOR parity`. This is a **difference array** of flip starts, consumed on the fly;
a queue of the active start positions (size ≤ k) is an equivalent bookkeeping.

**The same "leftmost element forces the move" argument** solves 1529 (minimum suffix flips), 3191 / 3192
(flip three consecutive / flip to the end), 2379-style windows, and Lights Out restricted to one row.

## Approaches

### 1. Scan left to right; a 0 (after the flips still covering it) forces a flip starting here; track the active flips with start marks

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: flip_marks -->

### 2. The same greedy with a queue holding the start positions of the flips that still cover the current index

**Complexity.** O(n) time, O(k) space.

<!-- code: queue_of_flips -->

## The general form

*Range operations decided greedily from the left, with a running count of active operations:*

- 995 Minimum Number of K Consecutive Bit Flips.
- 3191 Minimum Operations to Make Binary Array Elements Equal to One I (k = 3).
- 1529 Minimum Suffix Flips, 1094 Car Pooling (difference array).
- 1109 Corporate Flight Bookings, 370 Range Addition.
- 2528 Maximize the Minimum Powered City (greedy + difference array inside a binary search).

## Edge cases

- Already all ones (0).
- A zero within the last `k − 1` positions that earlier flips do not fix (−1).
- `k = 1` (flip every zero).
- `k = n` (all equal, or impossible).

## Related problems

- 3191, 1529, 1109 Corporate Flight Bookings, 370.
