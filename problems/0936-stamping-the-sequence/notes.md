## The task

Start with a string of `?` as long as `target`. One move places `stamp` at any position, overwriting the
letters there. Return a sequence of positions (at most `10 · len(target)` moves) that produces `target`, or
an empty array if impossible. Any valid sequence is accepted.

## Background

**Forwards is hard: later stamps destroy earlier ones.** Where to stamp first depends on everything that
comes later.

**Backwards is easy.** Consider the **last** stamp of a valid sequence: nothing overwrote it, so it appears in
`target` in full. Undo it: replace those cells by wildcards `?` ("could have been anything before"). Now the
second-to-last stamp must match the remaining string wherever its cells are not wildcards. Repeat:

```text
while some window matches the stamp, treating '?' as "matches anything",
      and contains at least one real letter:
    erase the window to '?';  record its position
the target is reachable  ⇔  everything gets erased;  answer = recorded positions in reverse
```

**Why greedy is safe.** Erasing a matching window only turns letters into wildcards, which can only make
other windows match more easily: an available un-stamp never has to be postponed. So any order of greedy
choices succeeds whenever a solution exists.

**Bound on the number of moves.** Each recorded window erases at least one new letter (windows of only
wildcards are skipped), and each window position is used at most once: at most `n − m + 1 ≤ n` moves.

**Cost.** Each sweep over the windows costs O((n − m) · m); every sweep erases something or stops, so at most
`n` sweeps. A queue-based version (each window tracks its still-mismatching cells, and erasing a cell
re-examines only the windows covering it) reaches O((n − m) · m) overall.

**The idea of reversing time** turns destructive operations into constructive ones: 803 (bricks falling: add
bricks back), 1970 (last day to cross: add land back), 2382, 780 (reaching points: walk back from the target).

## Approaches

### 1. Work backwards: repeatedly find a window that matches the stamp (wildcards allowed), erase it to wildcards, and reverse the order at the end

**Complexity.** O(n · (n − m) · m) in the worst case for this simple sweep.

<!-- code: unstamp_in_reverse -->

## The general form

*When operations overwrite or destroy, process them in reverse:*

- 936 Stamping The Sequence (un-stamp into wildcards).
- 803 Bricks Falling When Hit, 1970 Last Day Where You Can Still Cross.
- 780 Reaching Points, 991 Broken Calculator (work from the target).
- 2382 Maximum Segment Sum After Removals.
- 1526-style painting problems: 664 Strange Printer (interval DP instead).

## Edge cases

- `stamp == target` (one move).
- No window equal to the full stamp (impossible).
- A letter in `target` at a position the stamp can never produce (first or last letter must match the
  stamp's).
- Stamps overlapping from both sides.

## Related problems

- 803 Bricks Falling When Hit, 780 Reaching Points, 664 Strange Printer.
