class Solution:
    def resultsArray(self, queries: List[List[int]], k: int) -> List[int]:
        heap = []  # negated distances: the k smallest, biggest on top
        res = []
        for x, y in queries:
            heapq.heappush(heap, -(abs(x) + abs(y)))
            if len(heap) > k:
                heapq.heappop(heap)  # no longer among the k nearest
            res.append(-heap[0] if len(heap) == k else -1)
        return res
