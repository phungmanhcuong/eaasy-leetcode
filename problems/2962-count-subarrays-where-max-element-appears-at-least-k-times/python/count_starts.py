class Solution:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        top = max(nums)
        total = copies = left = 0  # copies: copies of the largest value in the window
        for x in nums:
            copies += x == top
            while copies >= k:  # still enough without nums[left]?
                copies -= nums[left] == top
                left += 1
            total += left  # starts 0..left-1 all have at least k copies
        return total
