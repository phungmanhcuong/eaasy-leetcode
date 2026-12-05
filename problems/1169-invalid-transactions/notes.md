## The task

A transaction `"name,time,amount,city"` is *possibly invalid* if

- its amount exceeds 1000, **or**
- it occurs within (and including) 60 minutes of another transaction with the **same name** in a
  **different city**.

Return all possibly invalid transactions, in any order.

## Background

**Parse first, then apply the two rules.** Split each record at the commas and convert the numbers.

**Rule 2 is a pairwise relation inside each name.** Group the transactions by name (a hash map from name to
its records) and compare each transaction with the others of the same name. With at most 1000 records the
quadratic comparison is fine.

**Things that are easy to get wrong.**

- **Both** transactions of a conflicting pair are invalid, not only the later one.
- A transaction must be compared with **all** others of the same name, not just its neighbours in time: the
  nearest one may be in the same city while a slightly farther one is not.
- The boundary: a difference of exactly 60 minutes counts; an amount of exactly 1000 does not.
- Identical records are separate transactions: report each.
- The output must be the original strings.

**Faster for large inputs.** Sort each name's records by time and use a sliding window of 60 minutes that
maintains a count per city: a transaction is in conflict iff the window around it contains a different
city. O(n log n).

## Approaches

### 1. Parse the records, group them by name, and flag a transaction if its amount is too large or another one of the same name in a different city lies within 60 minutes

**Complexity.** O(n²) in the worst case (all records share one name), O(n) space.

<!-- code: group_by_name -->

## The general form

*Records with rules that relate pairs sharing a key: group by the key, then compare within groups.*

- 1169 Invalid Transactions.
- 1604 Alert Using Same Key-Card Three or More Times in a One Hour Period (sort + window).
- 1152 Analyze User Website Visit Pattern.
- 811 Subdomain Visit Count, 609 Find Duplicate File in System (parse and group).

## Edge cases

- A difference of exactly 60 minutes.
- An amount of exactly 1000.
- Same name and time window but the same city.
- Duplicate records.

## Related problems

- 1604, 811, 609.
