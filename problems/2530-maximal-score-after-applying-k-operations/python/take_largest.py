class Solution:
    def maxKelements(self, nums: List[int], k: int) -> int:
        heap = [-x for x in nums]  # a max-heap (stored negated)
        heapq.heapify(heap)
        score = 0
        for _ in range(k):
            top = -heapq.heappop(heap)  # the largest number gives the most
            score += top
            heapq.heappush(heap, -((top + 2) // 3))  # a third of it, rounded up
        return score
