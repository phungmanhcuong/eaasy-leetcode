## The task

A move takes one of the **first `k`** letters of a string and appends it to the end. Return the
lexicographically smallest string reachable after any number of moves.

## Background

The problem has two regimes, and seeing why is the whole solution.

**`k = 1`: only rotations.** The only move sends the first letter to the back: after `i` moves the string is
the rotation `s[i:] + s[:i]`. So the answer is the **smallest of the `n` rotations**. Comparing them directly
is O(n²): fine for n = 1000. (Booth's algorithm, or the Lyndon factorisation, finds the least rotation in
O(n); a suffix structure works as well.)

**`k ≥ 2`: every permutation.** With `k = 2` the moves can swap two **adjacent** letters while keeping
everything else in cyclic order:

- rotate until the pair to be swapped is at the front: `x y …`;
- move the **second** letter to the back, then the first: `… y x`: in cyclic order the two have exchanged
  places;
- rotations (always available by moving the first letter) put the string back in any phase.

Adjacent swaps generate all permutations (bubble sort is a proof), so any arrangement is reachable and the
answer is the **sorted** string. Larger `k` includes these moves.

```text
k == 1  →  min over rotations
k ≥ 2   →  sorted(s)
```

**The method.** Analyse what the allowed operation can *generate*: a group of permutations. For `k = 1` it is
the cyclic group (rotations); for `k ≥ 2` the full symmetric group. Similar "which arrangements are reachable"
arguments: 1202 (swaps within connected index groups), 2948, 777 (pieces that cannot pass each other).

## Approaches

### 1. k = 1: the smallest rotation; k >= 2: any order is reachable, so sort

**Complexity.** O(n²) for `k = 1` (comparing rotations), O(n log n) otherwise.

<!-- code: rotation_or_sort -->

## The general form

*Determine the set of reachable arrangements, then take its smallest member:*

- 899 Orderly Queue (rotations, or everything).
- 1202 Smallest String With Swaps (everything within each component).
- 1625 Lexicographically Smallest String After Applying Operations (small state space: BFS).
- 796 Rotate String (membership in the set of rotations).
- 2434 Using a Robot to Print the Lexicographically Smallest String (a stack-shaped restriction).

## Edge cases

- `k = 1` with the string already the least rotation.
- Several equal best rotations (periodic strings).
- `k ≥ 2` (sorted, whatever the start).
- A single letter.

## Related problems

- 1202 Smallest String With Swaps, 796 Rotate String, 1625.
