## The task

Convert the beginning of a string to a signed 32-bit integer the way C's `atoi` does: skip leading spaces, read one
optional `+` or `-`, read digits until a non-digit or the end, and clamp the result to [−2³¹, 2³¹ − 1]. No digits
read means 0.

## Background

**A parser is a state machine.** The rules describe phases, and each character is legal only in some of them:

```text
            space        sign          digit        anything else
start       start        signed        number       end
signed      end          end           number       end
number      end          end           number       end
```

Every "tricky" input of this problem is a cell of this table: `"+-12"` (a sign in state *signed* → end), `"- 5"`
(a space in state *signed* → end), `"0-1"` (a sign in state *number* → end). Writing the table first, then the code,
is how such problems are solved without a chain of patches.

**Clamping needs a test before the overflow** (see problem 7). With digits of a non-negative magnitude, the test
`res > (MAX − digit) / 10` is true exactly when `res × 10 + digit > MAX`.

## Approaches

### 1. One scan in four phases, clamp before overflow

Because the states are only ever visited in order (start → signed → number → end), the machine can be written as
three consecutive loops/ifs over one index.

**The limit.** The magnitude is compared with `MAX = 2³¹ − 1` for both signs. A negative input with magnitude
exactly 2³¹ triggers the test (2³¹ > MAX) and returns `MIN`, which is the right answer, so one test serves both
sides.

**Complexity.** Time O(n), space O(1), 32-bit arithmetic only.

**Choose it when** asked this question.

<!-- code: scan -->

### 2. Explicit state machine

Keep the state in a variable and move through the table for each character.

**Complexity.** The same.

**Choose it when** the grammar is larger (problem 65 Valid Number has eight states) or likely to change: a new
rule is a new table row, not a new nested `if`.

<!-- code: state_machine -->

## The general form

*Read a value from text under a grammar:* list the states, list the character classes, fill the table, and attach
an action to the transitions that need one (here: remember the sign, add a digit).

- 65 Valid Number: the same machine with a decimal point and an exponent.
- 468 Validate IP Address, 393 UTF-8 Validation: small machines per token.
- 224 / 227 calculators: the machine feeds a stack.

## Edge cases

- Empty text, only spaces, only a sign, two signs, a space after the sign.
- Leading zeros; digits followed by letters or a decimal point.
- Values exactly at, one beyond, and far beyond both limits (longer than 64 bits can hold).

## Related problems

- 7 Reverse Integer, 65 Valid Number, 12 / 13 Roman numerals.
