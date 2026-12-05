class Solution:
    def areConnected(self, n: int, threshold: int, queries: List[List[int]]) -> List[bool]:
        parent = list(range(n + 1))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for z in range(threshold + 1, n + 1):  # every common divisor above the threshold
            for m in range(2 * z, n + 1, z):
                parent[find(z)] = find(m)  # z and its multiples share the divisor z
        return [find(a) == find(b) for a, b in queries]
