## The task

Each equation is `"x==y"` or `"x!=y"` over single-letter variables. Decide whether integers can be assigned
to the variables so that all equations hold.

## Background

**Equality is an equivalence relation.** The `==` constraints partition the variables into classes that must
share a value (reflexive, symmetric, **transitive**). Variables in different classes can always be given
different values (there are infinitely many integers). Therefore:

```text
satisfiable  ⇔  no "x != y" has x and y in the same equality class
```

**Two passes.**

1. Process **all** equalities first: union the two variables.
2. Then check every inequality: fail if both sides have the same representative.

**Why not one pass in input order.** An inequality may appear before the equalities that contradict it
(case 6): the classes must be complete before any inequality is tested.

**Union-find vs. graph labelling.** With 26 variables either is trivial; union-find is the idiomatic tool
for "merge classes, then query whether two items are in the same class". DFS labelling of the equality graph
gives the same classes.

**Generalisations.** 399 (evaluate division: equalities with ratios, weighted union-find), 886 / 785
(inequality-only constraints with two values: bipartiteness), 1061 (smallest equivalent string), 2-SAT-style
problems.

## Approaches

### 1. Union the variables of every equality, then verify that no inequality joins two variables of the same group

**Complexity.** O(n) operations on 26 elements.

**Choose it when** asked this question.

<!-- code: union_then_check -->

### 2. Build the equality graph, label its components by DFS, then check the inequalities

**Complexity.** O(n) time.

<!-- code: colour_components -->

## The general form

*Equivalence constraints plus separation constraints: build the classes, then test the separations.*

- 990 Satisfiability of Equality Equations.
- 399 Evaluate Division (classes with weights).
- 1061 Lexicographically Smallest Equivalent String.
- 886 Possible Bipartition, 785 Is Graph Bipartite? ("different" constraints with two colours).
- 721 Accounts Merge, 547 Number of Provinces.

## Edge cases

- `a != a` (never satisfiable).
- `a == a` (no information).
- Contradiction through a chain of equalities.
- An inequality listed before the equalities.

## Related problems

- 399 Evaluate Division, 1061, 547 Number of Provinces.
