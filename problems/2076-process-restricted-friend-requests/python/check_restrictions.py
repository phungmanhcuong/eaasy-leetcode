class Solution:
    def friendRequests(self, n: int, restrictions: List[List[int]], requests: List[List[int]]) -> List[bool]:
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        res = []
        for u, v in requests:
            a, b = find(u), find(v)
            ok = a == b or all({find(x), find(y)} != {a, b} for x, y in restrictions)  # no forbidden pair joined
            if ok:
                parent[a] = b
            res.append(ok)
        return res
