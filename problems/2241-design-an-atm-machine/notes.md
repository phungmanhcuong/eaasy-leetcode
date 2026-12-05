## The task

An ATM holds notes of $20, $50, $100, $200 and $500. Support deposits, and withdrawals that follow a fixed rule: use as
many of the largest note as possible, then the next largest, and so on. If that rule cannot pay the exact amount, the
withdrawal fails and nothing changes.

## Background

**Follow the rule exactly.** This is not "find any way to pay": the machine always takes the largest notes first, even if
another mix would have worked. So simulate the rule.

**Commit only on success.** Work out the notes first; remove them from the machine only if the amount came out exact.

## Approaches

### 1. Keep the count of each note; to withdraw, take as many of the largest note as fit, then the next, and so on; only if the amount is paid exactly, remove the notes, otherwise change nothing

**Complexity.** O(1) per call.

<!-- code: largest_notes_first -->

## The general form

*Transactions: work out the whole change first, then apply it only if it is valid.*

- 2241 Design an ATM Machine.
- 2043 Simple Bank System.

## Edge cases

- A failed withdrawal leaves the notes unchanged.
- The greedy rule fails even though another mix would work.

## Related problems

- 2043.
