## The task

Remove exactly `k` digits from a non-negative number given as a string so that the remaining digits (in their
original order) form the smallest possible number. Return it without leading zeros (`"0"` if nothing is left).

## Background

**Which single digit should go?** All results of removing one digit have the same length, so they are compared
digit by digit from the left: the earliest position where something improves decides. Scan from the left for
the first digit that is **larger than its successor** (a "descent") and remove it: the smaller successor moves
up into a more significant position. If the digits never descend, remove the last one.

```text
1432219  →  remove 4 (4 > 3)  →  132219  →  remove 3 (3 > 2)  →  12219  →  remove the second 2 (2 > 1)  →  1219
```

**Repeating this k times is correct** (each step is the best single removal and the problem has optimal
substructure) and costs O(n·k). **The monotonic stack does all k removals in one pass:** after removing a
descent, the next descent can only be at the same place or to the right of the previous digit, never further
left. So keep the digits processed so far on a stack:

```text
for each digit c:
    while removals remain and the top of the stack is larger than c:   pop   (that was a descent)
    push c
```

The stack stays non-decreasing as long as the budget lasts.

**Three loose ends, each a classic bug:**

1. **Leftover budget.** If the scan ends with removals unused, the kept digits are non-decreasing: remove from
   the **end**.
2. **Leading zeros.** `10200` minus the `1` is `0200` → strip to `200`.
3. **Empty result.** If everything is stripped or removed, return `"0"`.

This is the base problem of the "smallest subsequence by a monotonic stack with a removal budget" family
(table in problem 316).

## Approaches

### 1. Monotonic stack: pop a larger digit while removals remain

**Complexity.** Each digit is pushed and popped at most once: O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: monotonic_stack -->

### 2. k times: delete the first digit that is larger than its successor

**Complexity.** O(n·k): correct, too slow when both are 10⁵ (marked slow); the form in which the greedy is
easiest to justify.

<!-- code: remove_first_descent -->

## The general form

See the table in [problem 316](../0316-remove-duplicate-letters/README.md): *the smallest (or largest)
subsequence of a given length is built with a monotonic stack; the constraint decides when popping is allowed.*

- 402 Remove K Digits (budget = k removals).
- 1673 Find the Most Competitive Subsequence (keep k: budget = n − k).
- 321 Create Maximum Number (largest, from two arrays).
- 316 / 1081 (budget = "this letter occurs again").
- 1881 Maximum Value after Insertion (the mirror image: where to *insert* a digit).

## Edge cases

- `k` equals the length (the result is `"0"`).
- Leading zeros after a removal.
- Digits already non-decreasing (remove from the end).
- Equal neighbouring digits (not a descent: keep both).

## Related problems

- 316 Remove Duplicate Letters, 1673 Find the Most Competitive Subsequence, 321 Create Maximum Number, 738
  Monotone Increasing Digits.
