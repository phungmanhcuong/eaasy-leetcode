## The task

Choose some of the numbers (possibly none) so that their sum is divisible by 3 and as large as possible.
Return that sum.

## Background

**Only the remainder mod 3 matters for divisibility.** So keep three numbers while scanning: the best sum
found so far with remainder 0, with remainder 1, and with remainder 2. Each new number can be added to any
of them, which moves that sum to a new remainder:

```text
for each x:  for each best[r]:  s = best[r] + x  →  update best[s % 3]
```

The answer is `best[0]`. (Start with `best[0] = 0` for "take nothing" and the other two impossible.)

**A second view: start from everything and drop as little as possible.** Take all the numbers. If the total
has remainder 1, you must drop either **one** number with remainder 1 or **two** numbers with remainder 2
(2 + 2 = 4, remainder 1). Drop whichever costs less. Remainder 2 is symmetric. Only the smallest one or two
numbers of each class are needed.

**DP over remainders** (states = remainder classes) solves many "sum divisible by k" problems: 1363
(largest multiple of three: digits), 2023, 974 (subarrays, with prefix sums), 1590.

## Approaches

### 1. Keep the best sum for each remainder 0, 1, 2; every number can be added to each of them

**Complexity.** O(n) time, O(1) space.

<!-- code: dp_by_remainder -->

### 2. Take everything; if the total leaves remainder r, drop the cheapest one or two numbers that fix it

**Complexity.** O(n) time.

<!-- code: remove_smallest -->

## The general form

*Best subset with a sum condition modulo k: keep the best value for each remainder.*

- 1262 Greatest Sum Divisible by Three.
- 1363 Largest Multiple of Three.
- 974 Subarray Sums Divisible by K.
- 1590 Make Sum Divisible by P.

## Edge cases

- No valid non-empty choice (answer 0: choose nothing).
- Dropping two small numbers beats dropping one larger one, and the other way round.
- The total already divisible by 3.

## Related problems

- 1363, 974, 1590.
