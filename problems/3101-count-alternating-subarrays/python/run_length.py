class Solution:
    def countAlternatingSubarrays(self, nums: List[int]) -> int:
        total = run = 0  # run: length of the alternating run ending here
        for i, x in enumerate(nums):
            run = run + 1 if i and x != nums[i - 1] else 1
            total += run  # one subarray for each start inside the run
        return total
