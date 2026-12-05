class Solution:
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        heap = []  # (-squared distance, x, y): the farthest of the kept points on top
        for x, y in points:
            heapq.heappush(heap, (-(x * x + y * y), x, y))
            if len(heap) > k:
                heapq.heappop(heap)  # drop the farthest: k closest remain
        return [[x, y] for _, x, y in heap]
