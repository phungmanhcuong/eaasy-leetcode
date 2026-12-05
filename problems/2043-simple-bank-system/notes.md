## The task

Design a bank with accounts numbered from 1. `transfer`, `deposit` and `withdraw` return false (and change nothing)
if an account number is invalid or there is not enough money.

## Background

**Check first, then change.** Every operation validates the account numbers and the balance before touching anything.

## Approaches

### 1. Keep the balances; each operation checks the account numbers (1 to n) and the money available before changing anything

**Complexity.** O(1) per call.

<!-- code: checked_operations -->

## The general form

*Transactions: validate everything, then apply all changes.*

- 2043 Simple Bank System.
- 1603 Design Parking System.

## Edge cases

- Invalid account numbers.
- Not enough money.

## Related problems

- 1603.
