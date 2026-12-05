## The task

Decide whether a string is a valid number of the form: optional sign, then an integer or a decimal (`12`, `12.`,
`.5`, `12.5`), then optionally `e` or `E` followed by an optionally signed integer.

## Background

This problem has a low acceptance rate for one reason: people start coding rules and patch failures as they come.
The remedy is to **write the grammar down first**:

```text
number   = [sign] (digits ["." [digits]] | "." digits) [("e" | "E") [sign] digits]
```

A grammar of this kind (no nesting, no counting) is a *regular language*, and every regular language is
recognised by a **finite state machine**: a fixed set of states, a table "state × character class → next state",
and a set of accepting states. Problem 8 (atoi) had three states; this one has nine.

```text
start --sign--> sign --digit--> int --dot--> int_dot --digit--> frac --e--> exp --digit--> exp_int
  \---------------digit--------^  \------------e-----------------------^      \--sign--> exp_sign --digit--^
  \--dot--> dot --digit--> frac                    accepting: int, int_dot, frac, exp_int
```

The two "dot" states are different on purpose: `"12."` is a complete number, `"."` is not. That distinction is
where most hand-written solutions go wrong.

**The compressed form.** Many states differ only in facts that a few booleans can hold: "seen a digit in this
part", "seen a dot", "seen an exponent". Three flags and four rules implement the same machine in a dozen lines.

## Approaches

### 1. One scan with three flags

Rules, one per character class:

- digit: note it;
- sign: only at index 0 or right after `e`/`E`;
- dot: only once and not after the exponent;
- `e`/`E`: only once, only after a digit; then reset the digit flag, because the exponent needs digits too.

At the end a digit must have been seen in the last part.

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question: short and, with the rules stated, checkable.

<!-- code: flags_scan -->

### 2. Explicit state machine with a transition table

**Complexity.** The same.

**Choose it when** the grammar may grow or must be reviewed by others: the table is the specification, and a
missing transition is visibly a rejection. This is how lexers are generated from grammars.

<!-- code: state_machine -->

## The general form

*Validate text against a regular grammar:* states + character classes + table + accepting set.

- 8 String to Integer (atoi): the same with an action (accumulate digits).
- 468 Validate IP Address, 393 UTF-8 Validation, 831 Masking Personal Information.
- A regular expression is the same machine written compactly:
  `^[+-]?(\d+\.?\d*|\.\d+)([eE][+-]?\d+)?$`.
- Nested structures (brackets, arithmetic with parentheses) are **not** regular; they need a stack (20, 224).

## Edge cases

- `"."`, `"e"`, `"+"`, `"+."`: no digits at all.
- `"4."` and `".9"` are valid; `".e1"` is not.
- An exponent without digits (`"1e"`, `"4e+"`) or with a dot (`"99e2.5"`).
- A sign anywhere but the start or right after the exponent letter.

## Related problems

- 8 String to Integer (atoi), 468 Validate IP Address, 393 UTF-8 Validation.
