class Solution:
    def repeatedNTimes(self, nums: List[int]) -> int:
        seen = set()
        for x in nums:
            if x in seen:
                return x  # every other value occurs exactly once
            seen.add(x)
        return -1  # not reached
