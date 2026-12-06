# Templates

Short, tested building blocks that the [technique pages](../patterns/README.md) explain. Each one is in Python
(`lib/python/`) and Java (`lib/java/`, only `java.util`). Copy the one you need into a solution.

| Template | Python | Java | Used for |
|---|---|---|---|
| Binary search on a yes/no rule | [binary_search.py](python/binary_search.py) | [BinarySearch.java](java/BinarySearch.java) | [Binary search](../patterns/binary-search.md) |
| Two pointers | [two_pointers.py](python/two_pointers.py) | [TwoPointers.java](java/TwoPointers.java) | [Two pointers](../patterns/two-pointers.md) |
| Sliding window | [sliding_window.py](python/sliding_window.py) | [SlidingWindow.java](java/SlidingWindow.java) | [Sliding window](../patterns/sliding-window.md) |
| Prefix sums, difference array | [prefix_sums.py](python/prefix_sums.py) | [PrefixSums.java](java/PrefixSums.java) | [Prefix sums](../patterns/prefix-sums.md) |
| Next greater, window maximum | [monotonic_stack.py](python/monotonic_stack.py) | [MonotonicStack.java](java/MonotonicStack.java) | [Monotonic stack](../patterns/monotonic-stack.md) |
| Union-find | [union_find.py](python/union_find.py) | [UnionFind.java](java/UnionFind.java) | [Union-find](../patterns/union-find.md) |
| Grid BFS | [bfs.py](python/bfs.py) | [Bfs.java](java/Bfs.java) | [BFS](../patterns/bfs.md) |
| Dijkstra | [dijkstra.py](python/dijkstra.py) | [Dijkstra.java](java/Dijkstra.java) | [Shortest paths](../patterns/shortest-paths.md) |
| Topological sort | [topo_sort.py](python/topo_sort.py) | [TopoSort.java](java/TopoSort.java) | [Topological sort](../patterns/topological-sort.md) |
| Lowest common ancestor | [lca.py](python/lca.py) | [Lca.java](java/Lca.java) | [Trees](../patterns/trees.md) |
| Fenwick tree | [fenwick.py](python/fenwick.py) | [Fenwick.java](java/Fenwick.java) | [Range query trees](../patterns/range-query-trees.md) |
| Segment tree | [segment_tree.py](python/segment_tree.py) | [SegmentTree.java](java/SegmentTree.java) | [Range query trees](../patterns/range-query-trees.md) |
| Sparse table | [sparse_table.py](python/sparse_table.py) | [SparseTable.java](java/SparseTable.java) | [Range query trees](../patterns/range-query-trees.md) |
| Trie | [trie.py](python/trie.py) | [Trie.java](java/Trie.java) | [Trie](../patterns/trie.md) |
| KMP and Z-function | [kmp.py](python/kmp.py) | [Kmp.java](java/Kmp.java) | [String algorithms](../patterns/strings.md) |
| Binomials mod p, sieve | [mod_math.py](python/mod_math.py) | [ModMath.java](java/ModMath.java) | [Number theory](../patterns/number-theory.md) |

## Check them

Each template is compared with a slow, obviously correct version on random inputs:

```bash
python3 lib/python/test_lib.py
javac -d build/lib lib/java/*.java && java -cp build/lib LibTest
```

CI runs both on every push.
