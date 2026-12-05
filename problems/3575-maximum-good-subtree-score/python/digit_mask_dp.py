class Solution:
    def goodSubtreeSum(self, vals: List[int], par: List[int]) -> int:
        n = len(vals)
        kids = defaultdict(list)
        for i in range(1, n):
            kids[par[i]].append(i)
        order = [0]  # BFS order: parents before children
        for v in order:
            order.extend(kids[v])

        def digits(x: int) -> int:
            """The set of digits of x, or -1 if some digit repeats."""
            mask = 0
            for ch in str(x):
                bit = 1 << int(ch)
                if mask & bit:
                    return -1
                mask |= bit
            return mask

        def merge(a, b):
            """Combine two independent groups: their digit sets must not overlap."""
            items_a = {m: v for m, v in a.items()}
            res = {}
            for ma, va in items_a.items():
                for mb, vb in b.items():
                    if ma & mb == 0 and va + vb > res.get(ma | mb, -1):
                        res[ma | mb] = va + vb
            return res

        best = [None] * n  # best[v]: digit set -> largest sum using exactly those digits
        total = 0
        for v in reversed(order):
            cur = {0: 0}
            for c in kids[v]:
                cur = merge(cur, best[c])
            own = digits(vals[v])
            if own != -1:  # v's own digits are all different
                for m, s in list(cur.items()):
                    if m & own == 0 and s + vals[v] > cur.get(m | own, -1):
                        cur[m | own] = s + vals[v]
            best[v] = cur
            total += max(cur.values())
        return total % (10**9 + 7)
