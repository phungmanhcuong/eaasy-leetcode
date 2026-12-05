## The task

Two jugs hold `x` and `y` litres and there is unlimited water. Allowed operations: fill a jug completely, empty
a jug, pour one jug into the other until the source is empty or the destination is full. Decide whether exactly
`target` litres can be measured (in one jug or in both together).

## Background

**The state-space view.** A state is the pair (water in jug 1, water in jug 2); six operations lead to other
states. Breadth-first search from (0, 0) answers the question without any insight. After any operation at least
one jug is **empty or full**, so only O(x + y) of the (x + 1)(y + 1) pairs are reachable: the search is feasible
even for large jugs, though slow next to the formula.

**The number theory.** Every operation changes the total amount of water by a multiple of `x` or of `y` (fill:
+x or +y; empty: −x or −y in net effect, because a jug is only ever emptied after being topped up in units; pour:
no change). So every reachable total has the form

```text
a·x + b·y        with integers a, b (possibly negative)
```

**Bézout's identity:** the numbers of the form `a·x + b·y` are exactly the **multiples of gcd(x, y)**. So a
target that is not a multiple of the gcd is impossible. Conversely, every multiple of the gcd up to `x + y` can
be reached (by repeatedly filling one jug and pouring into the other, emptying the second whenever it is full:
the amounts cycle through all multiples of the gcd).

```text
possible   ⟺   target ≤ x + y   and   target mod gcd(x, y) == 0
```

`gcd` by Euclid's algorithm: `gcd(a, b) = gcd(b, a mod b)`, O(log min(a, b)) steps.

With jugs 3 and 5 (gcd 1) every amount from 0 to 8 is measurable; with 2 and 6 (gcd 2) only even amounts.

**The method.** A puzzle with "add or remove fixed quantities" operations is usually a statement about linear
combinations, and therefore about the gcd. When the algebra is not seen, the BFS over states is the fallback
that always works (and is the right tool when the operations are less regular, as in problem 773 or 752).

## Approaches

### 1. Possible exactly when target <= x + y and gcd(x, y) divides target

**Complexity.** O(log min(x, y)).

**Choose it when** asked this question; name Bézout's identity.

<!-- code: gcd -->

### 2. Breadth-first search over the reachable (jug1, jug2) states

**Complexity.** O(x + y) reachable states, six moves each (marked slow for the largest inputs).

**Choose it when** the mathematical argument is not available, or the sequence of moves is wanted.

<!-- code: bfs_states -->

## The general form

*Reachability under additive moves:* linear combinations and the gcd.

- 365 Water and Jug Problem (two generators, bounded total).
- 1250 Check If It Is a Good Array (gcd of the whole array equals 1 ⇔ 1 is a combination).
- 2543 Check if Point Is Reachable, 780 Reaching Points (work backwards with gcd / modulo steps).
- 1071 Greatest Common Divisor of Strings (the same Euclid on lengths).
- State-space BFS when no algebra helps: 752 Open the Lock, 773 Sliding Puzzle, 127 Word Ladder.

## Edge cases

- Target larger than `x + y`.
- Target equal to `x`, to `y`, or to `x + y`.
- Jugs with a common factor that the target does not share.
- Equal jugs.

## Related problems

- 1250 Check If It Is a Good Array, 780 Reaching Points, 752 Open the Lock, 1071.
