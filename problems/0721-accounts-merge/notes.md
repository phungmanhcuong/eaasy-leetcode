## The task

Each account is a name followed by e-mail addresses. Two accounts belong to the same person if they **share an
e-mail** (directly or through a chain of accounts). Merge them: return one entry per person, the name followed
by the person's e-mails in sorted order. Accounts with the same name may still be different people.

## Background

**"Same if linked through a chain" means connected components.** The relation "shares an e-mail with" is not
transitive by itself, but the grouping asked for is its transitive closure: the components of a graph. Two
standard tools compute components: union-find and graph traversal.

**Union-find over account indices.** Keep a map `e-mail → the first account that listed it`. Scanning the
accounts, an e-mail that is already in the map **unions** the current account with that earlier account.
Afterwards, every e-mail is assigned to the root of its owner's set; group by root, sort each group, prepend
the name.

*What are the elements?* Accounts (few, indexed by integers) are the natural elements; e-mails are the "keys"
that cause unions. Running union-find directly on e-mail strings (with a map as parent table) is the
alternative.

**Graph of e-mails + DFS.** Make each e-mail a node; within one account connect all its e-mails. Connecting
every pair would create O(k²) edges for an account with `k` e-mails: a **star** (first e-mail ↔ each other
e-mail) connects them equally well with `k − 1` edges. Then a DFS/BFS from each unvisited e-mail collects one
person's addresses.

**Details.**

- **Never merge by name**: the name is only a label attached to the result.
- An e-mail can be repeated within one account; a set or the visited check removes duplicates.
- The output lists must be sorted; the order of the persons is free.

**Cost.** Near-linear in the total number of e-mails `E` for the grouping, plus O(E log E) for sorting.

## Approaches

### 1. Union-find over accounts: an e-mail seen before joins the two accounts

**Complexity.** O(E·α(n) + E log E) time, O(E) space.

**Choose it when** asked this question.

<!-- code: union_find_emails -->

### 2. Graph of e-mails (each account links its e-mails); a DFS collects each component

**Complexity.** O(E log E) time, O(E) space.

**Choose it when** you prefer a traversal.

<!-- code: email_graph_dfs -->

## The general form

See the union-find table in [problem 684](../0684-redundant-connection/README.md).

*Items that share a key belong together (transitively): union by key.*

- 721 Accounts Merge (accounts sharing e-mails).
- 839 Similar String Groups, 947 Most Stones Removed with Same Row or Column (stones sharing a row/column).
- 1202 Smallest String With Swaps (indices joined by allowed swaps; sort inside each component).
- 990 Satisfiability of Equality Equations.
- 2092 Find All People With Secret (unions per time step).

## Edge cases

- Two people with the same name and no common e-mail (kept apart).
- Accounts linked only through a third account.
- An account with one e-mail.
- Duplicate e-mails within an account.

## Related problems

- 547 Number of Provinces, 684 Redundant Connection, 1202 Smallest String With Swaps, 839.
