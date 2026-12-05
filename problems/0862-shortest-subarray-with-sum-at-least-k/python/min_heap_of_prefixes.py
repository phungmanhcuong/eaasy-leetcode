class Solution:
    def shortestSubarray(self, nums: List[int], k: int) -> int:
        n = len(nums)
        heap = [(0, 0)]  # (prefix sum, index); the smallest prefix sum on top
        total = 0
        best = n + 1
        for end in range(1, n + 1):
            total += nums[end - 1]
            # the smallest earlier prefix gives the largest window sum; every start that reaches k is finished
            while heap and total - heap[0][0] >= k:
                best = min(best, end - heappop(heap)[1])
            heappush(heap, (total, end))
        return -1 if best > n else best
