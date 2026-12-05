class Solution:
    def halveArray(self, nums: List[int]) -> int:
        heap = [-x for x in nums]  # a max-heap (stored negated)
        heapq.heapify(heap)
        target, removed, ops = sum(nums) / 2, 0.0, 0
        while removed < target:
            top = -heapq.heappop(heap)  # the largest number: halving it removes the most
            removed += top / 2
            heapq.heappush(heap, -top / 2)
            ops += 1
        return ops
