## The task

Each string has 10 phone digits, a gender letter, 2 age digits and 2 seat digits. Count the people older than 60.

## Background

**The age is always at the same place:** characters 11 and 12.

## Approaches

### 1. The age is the two characters after the 11-character phone number and gender; count the people older than 60

**Complexity.** O(n).

<!-- code: read_age -->

## The general form

*Fixed-layout records: read each field from its known position.*

- 2678 Number of Senior Citizens.
- 1185 Day of the Week.

## Edge cases

- Exactly 60 (not counted).

## Related problems

- 1185.
