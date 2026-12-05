## The task

An attendance record is a string over `A` (absent), `L` (late) and `P` (present). The student gets an award if
the record has **fewer than two** absences in total and **never three or more consecutive** late days. Decide
it.

## Background

Two independent conditions of different kinds:

- a **global count** (`A` at most once): a counter over the whole string;
- a **local run** (no `LLL`): a counter that grows on `L` and **resets** on anything else (the "run ending
  here" variable of problem 485).

One pass maintains both and can stop at the first violation.

With library functions the two conditions are one line each: count a character, search for a substring.

**Why look at such a simple problem carefully:** the pair *(number of absences so far, current run of late
days)* is exactly the **state** of this checker, and it takes only 2 × 3 = 6 valid values. Problem 552 asks how
many records of length `n` are valid; its solution is a DP over these six states. Recognising the state of a
validator is the first step towards counting the strings it accepts.

## Approaches

### 1. One pass: count the absences and the current run of late days

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: one_pass_counters -->

### 2. Count 'A' and look for the substring LLL

**Complexity.** O(n) time.

**Choose it when** a one-liner is enough.

<!-- code: substring_checks -->

## The general form

*Validate a string with a few counters; the counters are the state of a small automaton:*

- 551 Student Attendance Record I (validate), 552 (count the valid strings: DP over the same states).
- 485 Max Consecutive Ones, 1446 Consecutive Characters (runs).
- 20 Valid Parentheses, 678 (a depth counter or range of depths).
- 65 Valid Number (an explicit state machine).

## Edge cases

- Exactly one absence; exactly two late days in a row.
- Late days separated by a single other day (the run resets).
- Absences that are not adjacent.

## Related problems

- 552 Student Attendance Record II, 485 Max Consecutive Ones, 1446 Consecutive Characters, 520 Detect Capital.
