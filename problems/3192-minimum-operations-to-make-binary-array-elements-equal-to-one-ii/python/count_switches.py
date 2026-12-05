class Solution:
    def minOperations(self, nums: List[int]) -> int:
        ops = 0  # also tells whether the current value is flipped (odd = flipped)
        for x in nums:
            if x ^ (ops & 1) == 0:  # the real value here is 0
                ops += 1  # flip from here to the end
        return ops
