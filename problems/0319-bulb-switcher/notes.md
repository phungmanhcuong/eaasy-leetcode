## The task

`n` bulbs start off. In round 1 every bulb is switched on; in round 2 every second bulb is toggled; in round
`i` every `i`-th bulb is toggled; after round `n` only the last bulb is toggled. How many bulbs are on at the
end?

## Background

**Follow one bulb instead of simulating the rounds.** Bulb number `b` is toggled in round `i` exactly when `i`
divides `b`. So bulb `b` is toggled once per **divisor** of `b`, and it ends up on when that number is **odd**.

**Which numbers have an odd number of divisors?** Divisors come in pairs `(d, b/d)`: for 12 they are (1, 12),
(2, 6), (3, 4), six in total. The pairing fails only when `d = b/d`, that is `d² = b`: a perfect square has one
unpaired divisor (for 16: (1, 16), (2, 8), and 4 alone), so its divisor count is odd. Every other number has an
even count.

Therefore the bulbs left on are exactly the perfect squares 1, 4, 9, 16, …, and the answer is the number of
squares not exceeding `n`:

```text
answer = ⌊√n⌋
```

**The method.** A simulation would take O(n log n) toggles (n/1 + n/2 + … + n/n) and `n` can be 10⁹. Changing
the point of view from "what does each round do" to "what happens to each item" is a standard move for toggle
and counting puzzles: it turns the process into a property of the item (here, the parity of its divisor count).

**Floating point.** `Math.sqrt` on an `int` is exact enough in practice (a double represents every 32-bit
integer exactly and the square root is correctly rounded), but the habit of correcting the result by ±1 with an
integer check costs nothing and matters for 64-bit inputs. Python's `math.isqrt` is exact for any size.

## Approaches

### 1. Count the perfect squares up to n: floor(sqrt(n))

**Complexity.** O(1).

**Choose it when** asked this question; give the divisor-pairing argument.

<!-- code: integer_sqrt -->

### 2. Count i with i * i <= n

**Complexity.** O(√n): about 31 600 steps at the limit.

**Choose it when** you want to avoid floating point altogether.

<!-- code: count_squares -->

## The general form

*Process puzzles answered by a property of each item:*

- 319 Bulb Switcher (odd number of divisors ⇔ perfect square).
- 1375 Number of Times Binary String Is Prefix-Aligned, 672 Bulb Switcher II (only a few distinct states are
  reachable: count them).
- 1529 Minimum Suffix Flips (count the changes between neighbours).
- 995 Minimum Number of K Consecutive Bit Flips (parity of the flips covering each position).
- 204 Count Primes, 2427: counting by divisors, the sieve point of view.

## Edge cases

- n = 0 (no bulbs).
- n exactly a perfect square, and one below it.
- The largest input (the square root must not be off by one).

## Related problems

- 672 Bulb Switcher II, 367 Valid Perfect Square, 69 Sqrt(x), 204 Count Primes.
