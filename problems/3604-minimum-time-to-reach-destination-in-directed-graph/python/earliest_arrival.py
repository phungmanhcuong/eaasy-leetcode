class Solution:
    def minTime(self, n: int, edges: List[List[int]]) -> int:
        out = defaultdict(list)
        for u, v, start, end in edges:
            out[u].append((v, start, end))
        arrive = [inf] * n
        arrive[0] = 0
        heap = [(0, 0)]
        while heap:
            t, u = heapq.heappop(heap)
            if t > arrive[u]:
                continue
            if u == n - 1:
                return t
            for v, start, end in out[u]:
                leave = max(t, start)  # wait until the edge opens
                if leave <= end and leave + 1 < arrive[v]:  # it must still be open
                    arrive[v] = leave + 1
                    heapq.heappush(heap, (leave + 1, v))
        return -1
