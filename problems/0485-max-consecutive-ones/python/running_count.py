class Solution:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        best = run = 0  # run: length of the run of ones that ends at the current position
        for x in nums:
            run = run + 1 if x == 1 else 0
            best = max(best, run)
        return best
