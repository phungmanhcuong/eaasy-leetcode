## The task

Reverse the decimal digits of a signed 32-bit integer. If the result does not fit in a signed 32-bit integer,
return 0. The statement adds: assume the machine cannot hold 64-bit integers.

## Background

**Digits by arithmetic.** `x % 10` is the last digit, `x / 10` removes it, and `res * 10 + d` appends a digit.
Three lines that take a number apart and build another are the base of every digit problem.

**Fixed-width integers overflow silently.** A Java `int` holds −2³¹ … 2³¹ − 1 = −2 147 483 648 … 2 147 483 647.
Going past either end wraps around without any error. The rule for safe arithmetic is: **test before the
operation, not after it.** For `res * 10 + digit` with a positive limit `MAX`:

```text
overflow  <=>  res > MAX / 10   or   (res == MAX / 10 and digit > MAX % 10)      (MAX % 10 = 7)
```

and the mirror test for the negative side (`MIN % 10 = −8`). The range is not symmetric: there is one more
negative number than positive ones, so `−MIN` does not exist, which is why code that starts with `abs(x)` in a
32-bit type is wrong for `x = MIN`.

**Language difference.** Java's `/` and `%` round towards zero (`−123 % 10 = −3`); Python's `//` and `%` round
towards minus infinity (`−123 % 10 = 7`). Python integers are also unbounded, so there the 32-bit limit must be
checked by hand.

## Approaches

### 1. Pop and push digits, check before overflow

Move digits from the end of `x` to the end of `res`, testing before each step whether the step would leave the
range.

**Complexity.** One step per digit: O(log₁₀ |x|), at most 10 steps. Space O(1).

**Choose it when** asked this question: it honours the "no 64-bit" rule.

> [!NOTE]
> For this problem the second half of each test can never be true: a 10-digit input starts with 1 or 2, so the
> last digit pushed is at most 2. The full test is kept because it is the correct general pattern (problem 8 needs
> it).

<!-- code: pop_push_digits -->

### 2. Reverse the decimal text, check the range

Convert to text, reverse, convert back, compare with the limits.

**Complexity.** The same O(number of digits), with a temporary string. It uses a 64-bit value (Java) or an
unbounded integer (Python), which the statement rules out, though the judge accepts it.

**Choose it when** writing a quick reference version for tests.

<!-- code: via_string -->

## The general form

*Process a number digit by digit under a size limit:*

- **Build with a limit check:** 8 String to Integer (atoi), 29 Divide Two Integers.
- **Take apart without building:** 9 Palindrome Number (reverse only half, which cannot overflow), 202 Happy
  Number, 258 Add Digits.
- **Other bases:** the same three lines with 2, 7 (504), 16 (405) or 26 (168 Excel column titles) in place of 10.

## Edge cases

- Negative numbers; trailing zeros (`120 → 21`).
- Results just inside and just outside the range (`1463847412` and `1563847412`).
- `x = −2³¹`: its absolute value does not fit in 32 bits.

## Related problems

- 8 String to Integer (atoi), 9 Palindrome Number, 190 Reverse Bits, 2 Add Two Numbers.
