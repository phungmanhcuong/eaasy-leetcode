## The task

Return the lexicographically smallest **subsequence** of `s` that contains every distinct letter of `s`
**exactly once**. (The same problem as 316, remove duplicate letters.)

## Background

**Greedy with a monotonic stack and a safety condition.** Build the answer left to right on a stack. When a
new letter `c` arrives:

1. if `c` is already on the stack, skip it (a second copy is not allowed, and the copy already placed is at
   least as good a position);
2. otherwise, while the top of the stack is **larger than `c`** *and* that top letter **occurs again
   later**, pop it: placing `c` before it gives a smaller string and the popped letter can be re-added from
   a later occurrence;
3. push `c`.

**The safety condition is "occurs again later".** A letter whose last occurrence has passed must stay: every
letter has to appear once. Precompute `last[c]`.

**Why it is optimal.** The stack is always the smallest valid prefix for the letters seen so far that can
still be completed: a pop only happens when it strictly improves the string and loses nothing.

**Cost.** Each character is pushed and popped at most once: O(n). The stack holds at most 26 letters.

**The pattern "smallest subsequence under a constraint = monotonic stack + how many removals are still
affordable"**: 402 (remove k digits: budget k), 321 (create maximum number), 1673 (most competitive
subsequence of length k: remaining elements must suffice), 2030.

## Approaches

### 1. Increasing stack: pop a larger letter when it occurs again later; never push a letter that is already on the stack

**Complexity.** O(n) time, O(1) space.

<!-- code: stack_with_last_occurrence -->

## The general form

*Lexicographically smallest subsequence with a feasibility rule for popping:*

| Problem | A pop is allowed when |
|---|---|
| 316 / 1081 distinct letters once | the popped letter occurs again later |
| 402 Remove K Digits | removals remain |
| 1673 Most Competitive Subsequence | enough elements remain to reach length k |
| 2030 Smallest K-Length Subsequence With Occurrences of a Letter | length and letter quotas still reachable |

## Edge cases

- All letters equal.
- Strictly decreasing letters without repeats (nothing can be popped).
- A letter already on the stack arriving again (skipped).
- The last occurrence of a large letter before a small one.

## Related problems

- 316 Remove Duplicate Letters, 402 Remove K Digits, 1673.
