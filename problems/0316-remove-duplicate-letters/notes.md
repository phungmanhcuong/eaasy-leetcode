## The task

Remove letters from a string so that every letter that occurs in it appears **exactly once**, keeping the
remaining letters in their original order. Among all such results return the smallest in dictionary order.
(Problem 1081 is the same problem.)

## Background

**Dictionary order is decided from the left.** A smaller letter earlier beats anything that happens later. So
the result should start with the smallest letter possible, then continue with the smallest possible, and so on.
The constraint is that no letter may be lost: a letter can only be skipped if **another copy of it comes
later**.

**The greedy rule.** Scan the string and build the result as a stack. For a new letter `c` that is not yet in
the result:

```text
while the top of the stack is larger than c  AND  that top letter occurs again later:
    pop it           (it will get a later, better place)
push c
```

and a letter that **is already in the result is skipped**.

- *Why popping is right:* the top letter `t > c` can still be added later (it has another copy), so replacing
  "… t …" by "… c … t" makes the result smaller at the position where it matters most.
- *Why not popping is forced:* if the top letter has no later copy, removing it would lose the letter.
- *Why skipping is right:* the invariant of the loop is that the letters on the stack, in their current order,
  are the best choice for the prefix read so far. A letter already on the stack sits in front of only smaller
  letters or letters with no later copy… pushing it again could only place it later, never earlier.

**Bookkeeping:** the **last index** of every letter (to answer "does it occur again?" in O(1)) and a **set of
letters on the stack**.

**The pattern.** This is the **monotonic stack as a greedy for the lexicographically smallest subsequence**:
keep the stack increasing as long as the constraint allows removals. The "budget" for removals differs per
problem: here it is "the letter occurs again", in 402 (Remove K Digits) it is a count `k`, in 321 it is a
length requirement.

## Approaches

### 1. Monotonic stack: pop a larger letter if it occurs again later

**Complexity.** Each letter is pushed and popped at most once per occurrence… at most 26 letters are on the
stack: O(n) time, O(alphabet) space.

**Choose it when** asked this question.

<!-- code: monotonic_stack -->

### 2. Pick the smallest letter that still leaves every letter available

The first letter of the answer is the smallest letter in the longest prefix after which **every** letter still
has a copy: scan until some letter's last copy is reached, and take the smallest letter seen up to there (its
first occurrence). Then continue with the rest of the string behind it, with that letter removed. At most 26
rounds.

**Complexity.** O(n) per round, at most 26 rounds: O(26·n).

**Choose it when** you want a solution whose correctness is argued directly from the definition of dictionary
order; the stack version is this argument made incremental.

<!-- code: greedy_recursive -->

## The general form

*Smallest (or largest) subsequence under a constraint, by a monotonic stack with a removal budget:*

| Problem | A larger top may be popped while |
|---|---|
| 316 / 1081 Remove Duplicate Letters | the top letter occurs again later |
| 402 Remove K Digits | fewer than k digits have been removed |
| 1673 Find the Most Competitive Subsequence | enough elements remain to reach length k |
| 321 Create Maximum Number | the same, for the largest, combined with a merge of two results |
| 2030 Smallest K-Length Subsequence With Occurrences of a Letter | length and a quota for one letter |

## Edge cases

- A letter whose only (or last) copy is at the current position: it cannot be popped.
- A letter already in the result appearing again (skip it).
- All letters equal.
- A string that is strictly decreasing (nothing can be improved).

## Related problems

- 402 Remove K Digits, 1081 Smallest Subsequence of Distinct Characters, 1673 Find the Most Competitive
  Subsequence, 321 Create Maximum Number.
