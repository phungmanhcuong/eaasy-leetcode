## The task

Starting from a positive integer `n`: if it is even, replace it by `n / 2`; if it is odd, replace it by `n + 1`
or `n − 1` (your choice). Return the minimum number of replacements needed to reach 1.

## Background

**The recursion from the definition.** Even numbers have no choice. For an odd `x`, both neighbours are even, so
the next step is forced too:

```text
f(1) = 0,    f(x) = 1 + f(x/2)   (x even),     f(x) = 2 + min( f((x−1)/2), f((x+1)/2) )   (x odd)
```

Although each odd value branches in two, the values reached at depth `d` are all close to `x / 2ᵈ` (only two
distinct ones per level), so with a memo there are O(log n) levels and a handful of states per level.

**Look at the bits.** Halving removes a trailing 0. The goal is to create trailing zeros cheaply. For an odd
number look at its last **two** bits:

```text
…01:   subtract 1 → …00         two halvings become available; adding 1 would give …10: only one
…11:   add 1      → …00 (carry) a whole run of trailing ones collapses; subtracting gives …10: only one
```

So: **if the number ends in `01` subtract, if it ends in `11` add.** `0111 (7) → 1000 → 100 → 10 → 1` takes 4
steps, while going down `7 → 6 → 3 → 2 → 1` also takes 4, and for longer runs of ones adding wins clearly
(`15 → 16 → … → 1`: 5 steps against 6).

**The exception: 3.** `3 = 11₂` would be sent to 4 (then 2, then 1: 3 steps), but `3 → 2 → 1` takes 2. At 3 the
run of ones is the whole number, and creating a higher bit costs more than it saves. Every solution must
special-case it.

**Overflow.** For `n = 2³¹ − 1` (all ones) the greedy adds 1, which does not fit in a signed 32-bit integer.
Use `long` (or an unsigned shift on the int).

## Approaches

### 1. Greedy on the last two bits: remove as many trailing ones as possible

**Complexity.** O(log n) steps, O(1) space.

**Choose it when** asked this question; state the rule and the exception.

<!-- code: bit_greedy -->

### 2. Recursion on the definition with a memo

**Complexity.** O(log n) levels with at most two values each (the memo makes this visible); effectively
O(log n).

**Choose it when** the greedy rule is not at hand: it is correct by construction.

<!-- code: memo_recursion -->

## The general form

*Fewest operations to reduce a number to a target with "halve / ±1" moves:* reason on the binary
representation.

- 397 Integer Replacement.
- 1342 Number of Steps to Reduce a Number to Zero (no choice: count bits).
- 991 Broken Calculator, 2139 Minimum Moves to Reach Target Score (work backwards from the target; halve
  greedily).
- 1404 Number of Steps to Reduce a Number in Binary Representation to One (the same carry reasoning on a
  string).
- 2571 Minimum Operations to Reduce an Integer to 0 (add or subtract powers of two: runs of ones again).

## Edge cases

- n = 1 (zero steps).
- n = 3 (subtract, although it ends in `11`).
- n = 2³¹ − 1 (overflow of `n + 1`).
- Powers of two (only halvings).

## Related problems

- 991 Broken Calculator, 1342, 1404, 2571.
