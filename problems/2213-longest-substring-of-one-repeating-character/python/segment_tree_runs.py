class Solution:
    def longestRepeating(self, s: str, queryCharacters: str, queryIndices: List[int]) -> List[int]:
        s = list(s)
        n = len(s)
        pre = [0] * (4 * n)  # longest run starting at the node's left end
        suf = [0] * (4 * n)  # longest run ending at the node's right end
        best = [0] * (4 * n)  # longest run inside the node

        def merge(node: int, lo: int, mid: int, hi: int) -> None:
            l, r = 2 * node, 2 * node + 1
            join = s[mid] == s[mid + 1]  # the runs at the middle can join
            pre[node] = pre[l] + pre[r] if join and pre[l] == mid - lo + 1 else pre[l]
            suf[node] = suf[r] + suf[l] if join and suf[r] == hi - mid else suf[r]
            best[node] = max(best[l], best[r], suf[l] + pre[r] if join else 0)

        def build(node: int, lo: int, hi: int) -> None:
            if lo == hi:
                pre[node] = suf[node] = best[node] = 1
                return
            mid = (lo + hi) // 2
            build(2 * node, lo, mid)
            build(2 * node + 1, mid + 1, hi)
            merge(node, lo, mid, hi)

        def update(node: int, lo: int, hi: int, pos: int) -> None:
            if lo == hi:
                return  # a single letter is always a run of 1
            mid = (lo + hi) // 2
            if pos <= mid:
                update(2 * node, lo, mid, pos)
            else:
                update(2 * node + 1, mid + 1, hi, pos)
            merge(node, lo, mid, hi)

        build(1, 0, n - 1)
        res = []
        for c, i in zip(queryCharacters, queryIndices):
            s[i] = c
            update(1, 0, n - 1, i)
            res.append(best[1])
        return res
