"""Check every template against a brute-force version on random inputs. Run: python3 lib/python/test_lib.py"""
import itertools
import os
import random
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from bfs import grid_distances
from binary_search import first_true
from dijkstra import dijkstra
from fenwick import Fenwick
from kmp import find_all, prefix_function, z_function
from lca import LCA
from mod_math import Binomials, primes_up_to
from monotonic_stack import next_greater, window_maxima
from prefix_sums import PrefixSums, apply_range_adds
from segment_tree import SegmentTree
from sliding_window import longest_window
from sparse_table import SparseTable
from topo_sort import topo_order
from trie import Trie
from two_pointers import pair_with_sum
from union_find import UnionFind

R = random.Random(7)
INF = float("inf")


def test_binary_search():
    for _ in range(300):
        lo = R.randint(-5, 5)
        hi = R.randint(lo - 1, 10)
        cut = R.randint(lo - 1, hi + 2)
        want = next((x for x in range(lo, hi + 1) if x >= cut), hi + 1)
        assert first_true(lo, hi, lambda x: x >= cut) == want


def test_prefix_sums():
    for _ in range(200):
        a = [R.randint(-9, 9) for _ in range(R.randint(1, 8))]
        p = PrefixSums(a)
        l = R.randrange(len(a))
        r = R.randint(l, len(a) - 1)
        assert p.range_sum(l, r) == sum(a[l:r + 1])
        ups = [(lambda l: (l, R.randint(l, len(a) - 1), R.randint(-3, 3)))(R.randrange(len(a))) for _ in range(3)]
        want = [sum(v for l2, r2, v in ups if l2 <= i <= r2) for i in range(len(a))]
        assert apply_range_adds(len(a), ups) == want


def test_sliding_window():
    for _ in range(300):
        a = [R.randint(0, 6) for _ in range(R.randint(0, 8))]
        lim = R.randint(0, 12)
        want = max([j - i for i in range(len(a)) for j in range(i + 1, len(a) + 1) if sum(a[i:j]) <= lim], default=0)
        assert longest_window(a, lim) == want


def test_monotonic_stack():
    for _ in range(300):
        a = [R.randint(0, 5) for _ in range(R.randint(1, 8))]
        want = [next((j for j in range(i + 1, len(a)) if a[j] > a[i]), -1) for i in range(len(a))]
        assert next_greater(a) == want
        k = R.randint(1, len(a))
        assert window_maxima(a, k) == [max(a[i:i + k]) for i in range(len(a) - k + 1)]


def test_union_find():
    for _ in range(200):
        n = R.randint(1, 8)
        uf, label = UnionFind(n), list(range(n))
        for _ in range(6):
            a, b = R.randrange(n), R.randrange(n)
            merged = label[a] != label[b]
            assert uf.union(a, b) == merged
            old = label[b]
            label = [label[a] if x == old else x for x in label]
        assert uf.groups == len(set(label))
        assert all((uf.find(i) == uf.find(j)) == (label[i] == label[j]) for i in range(n) for j in range(n))


def test_bfs():
    for _ in range(100):
        rows, cols = R.randint(1, 5), R.randint(1, 5)
        grid = ["".join(R.choice("..#") for _ in range(cols)) for _ in range(rows)]
        opens = [(r, c) for r in range(rows) for c in range(cols) if grid[r][c] == "."]
        if not opens:
            continue
        start = R.choice(opens)
        dist = grid_distances(grid, [start])
        # Bellman-Ford style relaxation as the reference
        ref = {cell: INF for cell in opens}
        ref[start] = 0
        for _ in range(len(opens)):
            for (r, c) in opens:
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if (nr, nc) in ref:
                        ref[(nr, nc)] = min(ref[(nr, nc)], ref[(r, c)] + 1)
        assert all(dist[r][c] == (-1 if ref[(r, c)] == INF else ref[(r, c)]) for r, c in opens)


def test_dijkstra():
    for _ in range(200):
        n = R.randint(1, 6)
        edges = [(R.randrange(n), R.randrange(n), R.randint(0, 9)) for _ in range(R.randint(0, 12))]
        ref = [INF] * n
        ref[0] = 0
        for _ in range(n):
            for u, v, w in edges:
                ref[v] = min(ref[v], ref[u] + w)
        assert dijkstra(n, edges, 0) == ref


def test_topo_sort():
    for _ in range(300):
        n = R.randint(1, 6)
        edges = [(R.randrange(n), R.randrange(n)) for _ in range(R.randint(0, 7))]
        has_order = any(all(p.index(u) < p.index(v) for u, v in edges) for p in itertools.permutations(range(n)))
        got = topo_order(n, edges)
        if has_order:
            assert sorted(got) == list(range(n)) and all(got.index(u) < got.index(v) for u, v in edges)
        else:
            assert got == []


def test_range_trees():
    for _ in range(200):
        a = [R.randint(-9, 9) for _ in range(R.randint(1, 9))]
        fw, st, sp = Fenwick(len(a)), SegmentTree(a), SparseTable(a)
        for i, x in enumerate(a):
            fw.add(i, x)
        l = R.randrange(len(a))
        r = R.randint(l, len(a) - 1)
        assert sp.query(l, r) == min(a[l:r + 1])
        for _ in range(5):
            i, v = R.randrange(len(a)), R.randint(-9, 9)
            fw.add(i, v - a[i])
            st.set(i, v)
            a[i] = v
            l = R.randrange(len(a))
            r = R.randint(l, len(a) - 1)
            assert fw.range_sum(l, r) == sum(a[l:r + 1])
            assert st.query(l, r) == min(a[l:r + 1])


def test_trie():
    for _ in range(200):
        words = ["".join(R.choice("ab") for _ in range(R.randint(0, 3))) for _ in range(4)]
        t = Trie()
        for w in words:
            t.insert(w)
        q = "".join(R.choice("ab") for _ in range(R.randint(0, 3)))
        assert t.contains(q) == (q in words)
        assert t.has_prefix(q) == any(w.startswith(q) for w in words)


def test_strings():
    for _ in range(300):
        s = "".join(R.choice("ab") for _ in range(R.randint(0, 9)))
        p = "".join(R.choice("ab") for _ in range(R.randint(1, 3)))
        assert find_all(s, p) == [i for i in range(len(s) - len(p) + 1) if s[i:i + len(p)] == p]
        assert prefix_function(s) == [max([k for k in range(i + 1) if s[:k] == s[i + 1 - k:i + 1]]) for i in range(len(s))]
        assert z_function(s) == [next((k for k in range(len(s) - i + 1) if k == len(s) - i or s[k] != s[i + k]), 0) for i in range(len(s))]


def test_mod_math():
    from math import comb
    b = Binomials(60)
    for n in range(61):
        for k in range(-1, n + 2):
            assert b.choose(n, k) == (comb(n, k) % (10**9 + 7) if 0 <= k <= n else 0)
    assert primes_up_to(100) == [p for p in range(2, 101) if all(p % d for d in range(2, p))]
    assert primes_up_to(1) == []


def test_lca():
    for _ in range(200):
        n = R.randint(1, 9)
        parent = [-1] + [R.randrange(i) for i in range(1, n)]
        lca = LCA(parent)

        def path(v):
            out = []
            while v >= 0:
                out.append(v)
                v = parent[v]
            return out

        a, b = R.randrange(n), R.randrange(n)
        pb = set(path(b))
        assert lca.query(a, b) == next(v for v in path(a) if v in pb)


def test_two_pointers():
    for _ in range(300):
        a = sorted(R.randint(-5, 5) for _ in range(R.randint(0, 7)))
        t = R.randint(-8, 8)
        got = pair_with_sum(a, t)
        exists = any(a[i] + a[j] == t for i in range(len(a)) for j in range(i + 1, len(a)))
        assert (got is not None) == exists
        if got:
            assert got[0] < got[1] and a[got[0]] + a[got[1]] == t


if __name__ == "__main__":
    tests = [(name, f) for name, f in sorted(globals().items()) if name.startswith("test_")]
    for name, f in tests:
        f()
    print(f"lib/python: {len(tests)} template tests passed")
