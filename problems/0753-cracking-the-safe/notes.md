## The task

A safe's password has `n` digits, each in `0 … k − 1`. The safe checks the **last `n` digits typed** after
every key press. Return a shortest string that is guaranteed to open the safe: one that contains every
possible password as a substring.

## Background

**The lower bound.** There are `kⁿ` passwords, and a string of length `L` has `L − n + 1` windows of length
`n`. So `L ≥ kⁿ + n − 1`, with equality only if every window is a **different** password. Such strings exist:
they are **de Bruijn sequences**.

**The graph that makes it an Euler problem.**

```text
nodes:  all strings of n − 1 digits                     (what the safe "remembers" between key presses)
edges:  typing digit d at node u goes to u[1:] + d      (the password typed is u + d)
```

Every password corresponds to exactly one **edge**. Typing a string is a walk in this graph; covering every
password exactly once is a walk that uses **every edge exactly once**: an **Eulerian circuit**. Each node has
`k` incoming and `k` outgoing edges and the graph is connected, so a circuit exists.

(Using passwords as nodes instead would ask for a Hamiltonian path, which is hard in general; moving the
objects of interest onto the edges is the key modelling step: the same trick as problem 332.)

**Hierholzer's algorithm.** A depth-first walk that follows unused edges until stuck (which can only happen
back at a node whose edges are exhausted) and **records each edge when backing out of it**. The recorded
sequence, read in the order produced, is an Eulerian circuit (reversed, which is equally valid here). The
answer is the edge digits followed by the starting node.

**The greedy construction.** Start with `n` zeros; repeatedly append the **largest** digit that makes the last
`n` digits a new password. Avoiding 0 as long as possible prevents returning to the all-zero node too early
(the only way to get stuck prematurely), and the walk ends having used every edge. It is short to write; the
proof is the "prefer-one" theorem for de Bruijn sequences.

**Checking an answer.** Many strings are valid, so the tests verify the property: the minimum length and
`kⁿ` distinct windows.

## Approaches

### 1. Eulerian circuit in the graph whose nodes are the (n-1)-digit strings and whose edges are the n-digit passwords

**Complexity.** O(kⁿ) edges, but each visit tries all k digits from the start, so O(kⁿ · k) steps (plus string operations of length n).

**Choose it when** asked this question; the method that generalises.

<!-- code: hierholzer_euler_circuit -->

### 2. Greedy: append the largest digit that produces an unseen password

**Complexity.** O(kⁿ · k) set lookups.

**Choose it when** a short construction is wanted and its correctness can be cited.

<!-- code: greedy_prefer_largest_digit -->

## The general form

*Use every edge exactly once: Eulerian path / circuit by Hierholzer.*

- 753 Cracking the Safe (de Bruijn graph).
- 332 Reconstruct Itinerary (Eulerian path, lexicographically smallest).
- 2097 Valid Arrangement of Pairs (Eulerian path in a directed multigraph).
- 2603-style edge-covering problems; 1971 (plain reachability, for contrast).
- 943 Find the Shortest Superstring (general strings: Hamiltonian path, bitmask DP).

## Edge cases

- `n = 1` (the nodes are the empty string; the answer is each digit once).
- `k = 1` (a single password: `n` zeros).
- The largest inputs (4096 edges: recursion depth of that order).

## Related problems

- 332 Reconstruct Itinerary, 2097 Valid Arrangement of Pairs, 943 Find the Shortest Superstring.
