class Solution:
    def maxSum(self, nums: List[int]) -> int:
        biggest = {}  # largest digit -> the biggest number seen so far with it
        best = -1
        for x in nums:
            d = max(str(x))
            if d in biggest:
                best = max(best, biggest[d] + x)  # pair with the biggest earlier one
            biggest[d] = max(biggest.get(d, 0), x)
        return best
