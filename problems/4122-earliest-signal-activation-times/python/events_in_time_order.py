class Solution:
    def earliestActivationTimes(self, n: int, edges: List[List[int]], requiredSignals: List[int]) -> List[int]:
        out = [[] for _ in range(n)]
        for u, v, d in edges:
            out[u].append((v, d))
        ans = [-1] * n
        got = [0] * n  # signals received so far
        ans[0] = 0
        pq = [(d, v) for v, d in out[0]]  # (arrival time, node)
        heapq.heapify(pq)
        while pq:
            t, v = heapq.heappop(pq)
            if ans[v] >= 0:
                continue  # already on
            got[v] += 1
            if got[v] == requiredSignals[v]:  # enough distinct neighbours now
                ans[v] = t
                for w, d in out[v]:
                    heapq.heappush(pq, (t + d, w))
        return ans
