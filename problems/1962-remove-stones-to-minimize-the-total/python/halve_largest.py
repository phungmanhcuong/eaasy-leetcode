class Solution:
    def minStoneSum(self, piles: List[int], k: int) -> int:
        heap = [-p for p in piles]  # negative values: the largest is on top
        heapq.heapify(heap)
        for _ in range(k):
            top = -heapq.heappop(heap)
            heapq.heappush(heap, -(top - top // 2))  # the biggest pile loses the most
        return -sum(heap)
