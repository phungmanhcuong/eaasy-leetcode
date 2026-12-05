## The task

People `0..n−1`. Some pairs are restricted: they may never become friends, directly or through others. Friend requests
come in order; each succeeds (and joins the two friend groups) unless it would make a restricted pair friends. Return
whether each request succeeds.

## Background

**Friend groups are union-find sets.** A request joins two groups.

**Check the restrictions before joining.** The join is forbidden if some restricted pair has one person in each of the
two groups. With at most 1,000 restrictions and 1,000 requests, checking every restriction per request is fast enough.

**Already in one group:** the request succeeds without changing anything.

## Approaches

### 1. Union-find over friend groups; for a request, find both groups; if merging them would put any restricted pair in one group, refuse; otherwise merge

**Complexity.** O(requests · restrictions · α(n)).

<!-- code: check_restrictions -->

## The general form

*Merging groups with forbidden pairs: union-find, and test the pairs before each merge.*

- 2076 Process Restricted Friend Requests.
- 547 Number of Provinces.

## Edge cases

- A request between people already in one group.

## Related problems

- 547.
