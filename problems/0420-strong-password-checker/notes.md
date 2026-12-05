## The task

A password is strong if it has 6 to 20 characters, contains at least one lowercase letter, one uppercase letter
and one digit, and has no three identical characters in a row. One step is an insertion, a deletion or a
replacement of one character. Return the minimum number of steps to make the password strong.

## Background

Three requirements, three operations; the difficulty is that **one operation can serve several requirements at
once**, and which operations are available cheaply depends on the length.

**The three needs.**

- `missing` = number of character types absent (0 to 3). Fixed by an insertion or a replacement, never by a
  deletion.
- **Runs** of `L ≥ 3` equal characters. A replacement of every third character breaks a run with `⌊L/3⌋`
  replacements (the most economical single-purpose fix); an insertion breaks it less efficiently; a deletion
  shortens it by one.
- The **length**.

**Case 1: fewer than 6 characters.** At least `6 − n` insertions are needed. Each insertion can add a missing
type and can be placed inside a run; with fewer than 6 characters the run requirement never needs more than the
other two. Answer: `max(6 − n, missing)`.

**Case 2: 6 to 20 characters.** No length change is needed. Break the runs by replacements, `Σ ⌊L/3⌋` in total;
each replacement can introduce a missing type. Answer: `max(Σ ⌊L/3⌋, missing)`.

**Case 3: more than 20 characters.** `n − 20` deletions are unavoidable. Deletions cannot add character types,
but they can **shorten runs and thereby save replacements**, and how much a deletion saves depends on the run's
length modulo 3:

```text
L mod 3 == 0:   1 deletion  saves one replacement     (aaa → aa;      aaaaaa needs 2, aaaaa needs 1)
L mod 3 == 1:   2 deletions save one replacement
L mod 3 == 2:   3 deletions save one replacement
```

After a run has been reduced to `L mod 3 == 2`, every further saving on any run costs 3 deletions. So spend the
deletion budget **greedily in order of cost**: first one deletion on each run with `L mod 3 == 0`, then two on
each run with `L mod 3 == 1`, then groups of three wherever runs of length ≥ 3 remain. Finally

```text
answer = (n − 20) + max( replacements still needed, missing )
```

**The lesson.** There is no clever data structure here: the solution is an **accounting argument** (which
operation pays for which requirement, and at what exchange rate), followed by a greedy on the cheapest
exchanges. Enumerate the cases by the constraint that restricts the available operations (here the length).

## Approaches

### 1. Three length cases; when too long, spend deletions on runs by their length modulo 3

**Complexity.** O(n) time, O(n) space for the run lengths.

<!-- code: greedy_by_length -->

## The general form

*Minimum edits to satisfy several rules at once:* count the deficit of each rule, find which operations can pay
for several rules together, and take the maximum where they overlap and the sum where they cannot.

- 420 Strong Password Checker.
- 2299 Strong Password Checker II (validation only).
- 1647 Minimum Deletions to Make Character Frequencies Unique, 1578 Minimum Time to Make Rope Colorful (greedy
  on runs).
- 72 Edit Distance (when the target is a specific string: DP instead of accounting).
- 767 Reorganize String, 984 String Without AAA or BBB (constructing strings without long runs).

## Edge cases

- The empty string (6 insertions).
- Short passwords with a run (`aaaaa`: insertions break the run and add types together).
- Exactly 20 characters.
- Long passwords where deletions alone remove all runs, and where they do not.
- Characters that are neither letters nor digits.

## Related problems

- 2299 Strong Password Checker II, 72 Edit Distance, 1578 Minimum Time to Make Rope Colorful, 984.
