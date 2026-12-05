class Solution:
    def findMaxAverage(self, nums: List[int], k: int) -> float:
        total = sum(nums[:k])  # the first window
        best = total
        for i in range(k, len(nums)):
            total += nums[i] - nums[i - k]  # one element enters, one leaves
            if total > best:
                best = total
        return best / k  # the window size is fixed: the largest sum gives the largest average
