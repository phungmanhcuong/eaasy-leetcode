## The task

On a phone keypad each digit 2–9 stands for three or four letters. Return every letter string that a given digit
string can spell, in any order. No digits give an empty list.

## Background

**Enumeration by a decision tree.** The answer is the *Cartesian product* of the letter groups: pick one letter
for the first digit, one for the second, and so on. Picture a tree: level `k` decides the letter of digit `k`,
every root-to-leaf path is one answer.

```text
"23":            ""
          a       b       c
        d e f   d e f   d e f      ->  ad ae af bd be bf cd ce cf
```

**Backtracking** is a depth-first walk of that tree with one shared, changing "current path":
*choose* (append), *explore* (recurse), *undo* (remove). The undo step is what makes one buffer enough.
This three-line pattern is the template for subsets, permutations, combinations, N-Queens and Sudoku; this problem
is its simplest form because no choice is ever invalid, so nothing is pruned.

**Counting first.** The number of answers is the product of the group sizes, up to 4ⁿ. Any algorithm must write
them all, so O(n · 4ⁿ) is optimal; with n ≤ 4 that is at most 256 strings.

## Approaches

### 1. Backtracking, one digit per level

**Complexity.** Time O(n · 4ⁿ): up to 4ⁿ leaves, each copied in O(n). Extra space O(n) for the path and the call
stack.

**Choose it when** asked this question, and as the pattern to learn for the harder enumeration problems.

<!-- code: backtracking -->

### 2. Build level by level

Start with the list `[""]`. For each digit, replace the list by every old string extended with every letter of
the digit. This is the breadth-first walk of the same tree.

**Complexity.** The same time; it keeps a whole level in memory, O(n · 4ⁿ).

**Choose it when** you prefer no recursion, or the levels themselves are useful. In Python
`itertools.product(*groups)` does the same in one call.

> [!NOTE]
> Starting from `[""]` and not from `[]` is the point: the empty string is the one way to spell zero digits, and
> a product over an empty list would stay empty for ever. The empty input is still handled separately because the
> task wants `[]` for it, not `[""]`.

<!-- code: iterative -->

## The general form

*Generate all objects built from a sequence of choices:*

```text
def build(pos):
    if pos == n: record(path); return
    for choice in options(pos, path):      # options may depend on what was chosen so far
        path.append(choice); build(pos + 1); path.pop()
```

| Problem | `options(pos, path)` |
|---|---|
| 17 (this one) | the letters of digit `pos` |
| 78 Subsets | take or skip element `pos` |
| 46 Permutations | the elements not yet in `path` |
| 22 Generate Parentheses | `(` if some are left, `)` if it would not exceed the `(` count |
| 51 N-Queens | the columns not attacked by the queens placed so far |

The lower rows add **pruning**: options that cannot lead to a valid result are not explored.

## Edge cases

- Empty input (the answer is `[]`, not `[""]`).
- Digits 7 and 9 have four letters.
- The same digit repeated.

## Related problems

- 22 Generate Parentheses, 39 Combination Sum, 46 Permutations, 78 Subsets, 51 N-Queens.
