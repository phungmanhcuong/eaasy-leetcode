## The task

A donut shop bakes in batches of `batchSize`. Groups of customers are served one at a time, in an order you
choose; a group is *happy* if its first customer gets a donut from a fresh batch (no leftovers from the previous
group). Return the most happy groups.

## Background

**Only remainders matter.** A group of size `g` uses up `g mod batchSize` of a batch, as far as leftovers go.
Groups with remainder 0 never leave leftovers: put them first, and they are all happy.

**For the rest, the order matters.** The state is: how many groups of each remainder are left (the leftover so
far is decided by what has been used). A group is happy when the leftover is 0 at its turn. Try each remainder
next and remember the results (*memoisation*).

**Size.** With at most 30 groups and batch size at most 9, the number of different count combinations stays
manageable. (Pairing groups whose remainders add up to the batch size first makes it even faster.)

## Approaches

### 1. Only each group's size mod batchSize matters; groups with remainder 0 are always happy; memoise over the counts of each remainder, the next group is happy when the leftover so far is 0

**Complexity.** Product of `(count + 1)` over remainders, times `batchSize`.

<!-- code: memo_remainders -->

## The general form

*Order items to maximise "clean starts": only remainders matter; memoise over the counts of each remainder.*

- 1815 Maximum Number of Groups Getting Fresh Donuts.
- 1681 Minimum Incompatibility.

## Edge cases

- Batch size 1 (everyone is happy).
- Groups that are multiples of the batch size.

## Related problems

- 1681.
