class Solution:
    def maxWeight(self, n: int, edges: List[List[int]], k: int, t: int) -> int:
        mask = (1 << t) - 1  # keep only weights below t
        cur = [1] * n  # bit s set: some path of j edges ending here weighs s (0 edges: weight 0)
        for _ in range(k):
            nxt = [0] * n
            for u, v, w in edges:
                nxt[v] |= (cur[u] << w) & mask  # extend by this edge
            cur = nxt
        best = max(cur)
        return -1 if best == 0 else max(c.bit_length() - 1 for c in cur)  # the heaviest weight
