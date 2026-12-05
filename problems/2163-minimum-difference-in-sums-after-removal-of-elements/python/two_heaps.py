class Solution:
    def minimumDifference(self, nums: List[int]) -> int:
        n = len(nums) // 3
        left_small = [0] * (3 * n)  # left_small[i]: sum of the n smallest in nums[0..i]
        heap, total = [], 0  # a max-heap (stored negated)
        for i in range(2 * n):
            heapq.heappush(heap, -nums[i])
            total += nums[i]
            if len(heap) > n:
                total += heapq.heappop(heap)  # drop the largest: keep the n smallest
            left_small[i] = total
        heap, total, best = [], 0, inf  # a min-heap
        for i in range(3 * n - 1, n - 1, -1):
            heapq.heappush(heap, nums[i])
            total += nums[i]
            if len(heap) > n:
                total -= heapq.heappop(heap)  # drop the smallest: keep the n largest
            if len(heap) == n:  # the second part is taken from nums[i..]
                best = min(best, left_small[i - 1] - total)
        return best
