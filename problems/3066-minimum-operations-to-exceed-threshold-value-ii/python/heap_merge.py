class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        heap = list(nums)
        heapq.heapify(heap)
        ops = 0
        while heap[0] < k:
            x = heapq.heappop(heap)  # the smallest
            y = heapq.heappop(heap)  # the next smallest
            heapq.heappush(heap, 2 * x + y)
            ops += 1
        return ops
