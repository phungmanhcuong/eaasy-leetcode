## The task

A non-negative integer is given as an array of its digits (most significant first, up to 10⁴ digits). Add
the integer `k` and return the result in the same form.

## Background

**The number does not fit in a machine word**: add digit by digit, like on paper, from the least significant
end.

**Trick: let `k` be the carry.** Instead of splitting `k` into digits and aligning two digit sequences, keep
a single integer `carry`, initially `k`:

```text
for each digit from the right:  carry += digit;  output carry % 10;  carry //= 10
then keep outputting digits while carry > 0
```

The loop condition `i ≥ 0 or carry > 0` covers both the case where `k` has more digits than the array and a
final carry out of the top digit.

**Output order.** Digits are produced least significant first: prepend to a linked list, or append and
reverse at the end.

**The addition family.** 66 (plus one), 67 (add binary), 2 / 445 (linked lists), 415 (strings), 43
(multiplication), 369. All are the same loop: `while digits remain or carry: sum, emit sum % base, carry =
sum // base`.

**In Python** the built-in big integers make `int("".join(...)) + k` work; the digit loop is what the
question is about, and what every other language requires.

## Approaches

### 1. Walk the digits from the right, using k itself as the running carry

**Complexity.** O(max(n, log k)) time and space.

<!-- code: add_k_as_carry -->

## The general form

*Positional addition with carry over digit sequences:*

- 989 Add to Array-Form of Integer.
- 66 Plus One, 67 Add Binary, 415 Add Strings.
- 2 Add Two Numbers, 445 Add Two Numbers II.
- 43 Multiply Strings.

## Edge cases

- `k` with more digits than the array.
- A carry out of the most significant digit (all nines).
- The number 0.
- A very long array with a small `k` (the carry dies out quickly).

## Related problems

- 66 Plus One, 415 Add Strings, 2 Add Two Numbers.
