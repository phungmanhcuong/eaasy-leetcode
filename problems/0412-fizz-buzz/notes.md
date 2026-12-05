## The task

For every `i` from 1 to `n` output `"FizzBuzz"` if `i` is divisible by 3 and 5, `"Fizz"` if divisible by 3,
`"Buzz"` if divisible by 5, and the number itself (as a string) otherwise.

## Background

A warm-up whose only trap is the **order of the tests**: "divisible by both" must be checked **before** the
single conditions, otherwise 15 is reported as `"Fizz"`. `i % 15 == 0` is the same as "divisible by 3 and by 5"
because 3 and 5 are coprime.

**The design point.** The if-chain grows badly: with a third rule (7 → "Bazz") it needs 2³ = 8 branches. The
observation that `"FizzBuzz"` is just `"Fizz"` + `"Buzz"` leads to a data-driven version: keep the rules in a
list, **append** the word of every rule that applies, and fall back to the number when nothing was appended.
Adding a rule is then one line of data. This "table of rules instead of nested conditions" refactoring is what
an interviewer is usually probing for with this question.

**Without the modulo operator** (a common follow-up): keep one countdown counter per rule and reset it when it
reaches zero.

## Approaches

### 1. Test divisibility by 15, 3 and 5

**Complexity.** O(n).

**Choose it when** asked this question.

<!-- code: conditions -->

### 2. Build each word by concatenating the parts that apply

**Complexity.** O(n · number of rules).

**Choose it when** asked how the code would cope with more rules.

<!-- code: concatenate -->

## The general form

*Classify each number by divisibility:*

- 412 Fizz Buzz.
- 1195 Fizz Buzz Multithreaded (the same output, coordinated between threads).
- 2652 Sum Multiples, 1015 (arithmetic with multiples; inclusion-exclusion for "divisible by a or b").
- 258 Add Digits, 263 Ugly Number (properties decided by remainders).

## Edge cases

- Multiples of 15 (both words, in the order Fizz then Buzz).
- n below 3 (numbers only).

## Related problems

- 1195 Fizz Buzz Multithreaded, 2652 Sum Multiples, 728 Self Dividing Numbers, 1018.
