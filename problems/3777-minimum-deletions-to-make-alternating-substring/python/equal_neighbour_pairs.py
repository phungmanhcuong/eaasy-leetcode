class Solution:
    def minDeletions(self, s: str, queries: List[List[int]]) -> List[int]:
        c = list(s)
        n = len(c)
        tree = [0] * (n + 1)

        def add(i: int, d: int) -> None:
            i += 1
            while i <= n:
                tree[i] += d
                i += i & -i

        def prefix(i: int) -> int:  # marks at pairs 0 .. i
            total, i = 0, i + 1
            while i > 0:
                total += tree[i]
                i -= i & -i
            return total

        for i in range(n - 1):
            if c[i] == c[i + 1]:
                add(i, 1)  # mark pair (i, i + 1)
        res = []
        for q in queries:
            if q[0] == 1:
                j = q[1]
                around = range(max(0, j - 1), min(j, n - 2) + 1)  # the pairs around j change
                for i in around:
                    if c[i] == c[i + 1]:
                        add(i, -1)
                c[j] = "B" if c[j] == "A" else "A"
                for i in around:
                    if c[i] == c[i + 1]:
                        add(i, 1)
            else:
                _, l, r = q
                res.append(prefix(r - 1) - prefix(l - 1) if r > l else 0)  # pairs (l, l+1) .. (r-1, r)
        return res
