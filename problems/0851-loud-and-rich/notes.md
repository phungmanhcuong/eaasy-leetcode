## The task

`richer[i] = [a, b]` says person `a` has more money than person `b` (the relations are consistent). Each person
has a distinct `quiet` value. For every person `x`, return the **least quiet-valued (quietest) person among
all who have at least as much money as `x`** (including `x`).

## Background

**A DAG and an aggregate over ancestors.** Draw an edge from the richer to the poorer person. "Everyone at
least as rich as `x`" is `x` plus all its **ancestors** (transitively). Collecting the ancestors of every node
separately costs O(n · (n + e)); the DP shares the work:

```text
answer(x) = the quietest among   x   and   answer(y) for every y directly richer than x
```

`answer(y)` already summarises everybody richer than `y`, so only **direct** edges are followed.

**Two standard ways to evaluate a DP on a DAG.**

- **Memoised DFS** ("pull"): compute `answer(x)` recursively from the directly richer people, caching results.
  Each node and edge is processed once.
- **Topological order** ("push"): start with the people nobody is richer than (their answers are final) and
  propagate each finished answer to the directly poorer people, releasing a person when all their richer
  neighbours are done (Kahn's algorithm).

Both are O(n + e).

**What is stored.** The answer is a **person** (an index), compared by `quiet[·]`: keep the index and look the
quietness up, do not store the quiet value alone.

**Pattern.** *The best (min / max / sum / count) over everything reachable from a node in a DAG* = DP in
topological order: 329 (longest increasing path), 1857 (largest colour value), 2192 (all ancestors: here the
aggregate is a set, so it is inherently quadratic), 1462.

## Approaches

### 1. For each person, the quietest among themselves and the answers of everyone directly richer (memoised)

**Complexity.** O(n + e) time and space.

**Choose it when** asked this question.

<!-- code: memo_dfs -->

### 2. Process people from the richest down, pushing each answer to the people directly poorer

**Complexity.** O(n + e) time and space.

**Choose it when** recursion is to be avoided.

<!-- code: topological_propagation -->

## The general form

*Aggregate over all ancestors (or descendants) in a DAG: one value per node, combined along direct edges.*

- 851 Loud and Rich (minimum by a key).
- 329 Longest Increasing Path in a Matrix (longest path).
- 1857 Largest Color Value in a Directed Graph (per-colour maxima).
- 2192 All Ancestors of a Node in a Directed Acyclic Graph (sets).
- 207 / 210 Course Schedule (the order itself).

## Edge cases

- No relations (everyone is their own answer).
- A richer person who is louder (the answer stays).
- Several richer people; diamonds (a common ancestor reached twice).
- A single person.

## Related problems

- 329 Longest Increasing Path in a Matrix, 2192, 1857, 210 Course Schedule II.
