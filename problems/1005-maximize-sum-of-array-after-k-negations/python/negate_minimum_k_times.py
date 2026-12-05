class Solution:
    def largestSumAfterKNegations(self, nums: List[int], k: int) -> int:
        heap = nums[:]
        heapq.heapify(heap)
        for _ in range(k):
            heapq.heapreplace(heap, -heap[0])  # flipping the minimum is always the best single flip
        return sum(heap)
