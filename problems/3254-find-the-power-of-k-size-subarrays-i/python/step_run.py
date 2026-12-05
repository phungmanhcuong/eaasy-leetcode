class Solution:
    def resultsArray(self, nums: List[int], k: int) -> List[int]:
        res = []
        run = 0  # numbers in the +1 run ending at i
        for i, x in enumerate(nums):
            run = run + 1 if i and x == nums[i - 1] + 1 else 1
            if i >= k - 1:
                res.append(x if run >= k else -1)  # the window ending at i
        return res
