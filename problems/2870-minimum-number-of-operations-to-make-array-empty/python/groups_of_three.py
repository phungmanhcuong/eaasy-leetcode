class Solution:
    def minOperations(self, nums: List[int]) -> int:
        ops = 0
        for c in Counter(nums).values():
            if c == 1:
                return -1  # a lone number can never be removed
            ops += (c + 2) // 3  # as many 3s as possible, the rest in 2s
        return ops
