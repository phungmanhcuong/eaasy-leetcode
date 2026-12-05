class Solution:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        total = run = 0  # run: in-range numbers in a row, ending here
        for x in nums:
            run = run + 1 if minK <= x <= maxK else 0
            total += run  # good subarrays ending here
        return total
