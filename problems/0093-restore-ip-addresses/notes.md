## The task

A string of digits is an IPv4 address with its dots removed. Return every valid address it could have been: four
parts, each a number from 0 to 255 written without leading zeros.

## Background

**Partition a string into a fixed number of valid pieces.** The search chooses the length of the first part (1,
2 or 3 digits), then of the second, and so on: at most 3⁴ = 81 leaves. The interest is in the **constraints and
the pruning**, which make this the model for "split a string under rules" problems.

**Validity of one part**

- 1 to 3 digits;
- no leading zero unless the part is exactly `"0"`;
- value ≤ 255.

**Pruning on what is left.** With `left` parts still to choose and `chars` characters unused, a solution needs
`left ≤ chars ≤ 3·left`. Testing this at the top of the recursion cuts off inputs that are too short or too long
at once, and it turns the end test into "no parts left" (then no characters are left either).

**Breaking the loop early.** Lengths are tried in increasing order. If the part starts with `0` and has more
than one digit, or exceeds 255, every longer part from the same position is invalid too: `break`, not `continue`.

**How this differs from problem 91 (Decode Ways).** Both cut a digit string into valid numbers. There only the
**count** was asked and the number of pieces was free, so a DP over positions sufficed. Here the pieces
themselves are wanted, so the search must walk each solution; and the count of pieces is fixed at four, which
would add a dimension to a DP.

## Approaches

### 1. Backtracking: choose the length of each of the four parts

**Complexity.** The input has at most 12 useful digits, so the work is bounded by a constant (81 leaves).

**Choose it when** asked this question; the same code handles "k parts" for any k.

<!-- code: backtracking -->

### 2. Three nested loops for the three cut positions

Four parts mean three cuts. Enumerate the cut positions with three loops, each cut 1 to 3 characters after the
previous, and validate the four pieces.

**Complexity.** At most 27 combinations.

**Choose it when** the number of parts is small and fixed, and flat code is preferred over recursion.

<!-- code: three_cuts -->

## The general form

*Split a string into pieces that each pass a test:* see the table in problem 91. The backtracking skeleton:

```text
build(pos, parts):
    if cannot be completed: return                     # pruning on what is left
    if done: record; return
    for each length:
        if piece s[pos:pos+length] is invalid: break or continue
        build(pos + length, parts + [piece])
```

- 131 Palindrome Partitioning: every piece a palindrome, any number of pieces.
- 140 Word Break II: every piece a dictionary word.
- 842 Split Array into Fibonacci Sequence, 306 Additive Number: each piece is the sum of the two before.
- 468 Validate IP Address: the validation half alone.

## Edge cases

- Fewer than 4 or more than 12 digits.
- Zeros: `"0"` is a valid part, `"00"` and `"01"` are not.
- 255 versus 256.

## Related problems

- 91 Decode Ways, 131 Palindrome Partitioning, 468 Validate IP Address, 140 Word Break II.
