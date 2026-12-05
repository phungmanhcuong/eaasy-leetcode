class Solution:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:
        res = []
        heap = []  # entries (-value, index): the largest value on top
        for i, x in enumerate(nums):
            heappush(heap, (-x, i))
            if i >= k - 1:
                while heap[0][1] <= i - k:
                    heappop(heap)  # the top is outside the window: discard it now
                res.append(-heap[0][0])
        return res
