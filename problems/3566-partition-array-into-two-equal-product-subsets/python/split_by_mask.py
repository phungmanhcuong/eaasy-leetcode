from math import prod


class Solution:
    def checkEqualPartitions(self, nums: List[int], target: int) -> bool:
        n = len(nums)
        for mask in range(1, (1 << n) - 1):  # both groups non-empty
            a = prod(x for i, x in enumerate(nums) if mask >> i & 1)
            b = prod(x for i, x in enumerate(nums) if not mask >> i & 1)
            if a == target and b == target:
                return True
        return False
