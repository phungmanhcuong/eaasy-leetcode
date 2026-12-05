class Solution:
    def areNumbersAscending(self, s: str) -> bool:
        nums = [int(t) for t in s.split() if t.isdigit()]
        return all(a < b for a, b in zip(nums, nums[1:]))  # must be strictly increasing
