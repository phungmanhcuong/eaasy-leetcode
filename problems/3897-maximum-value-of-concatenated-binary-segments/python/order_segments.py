class Solution:
    def maxValue(self, nums1: List[int], nums0: List[int]) -> int:
        mod = 10**9 + 7
        order = sorted(range(len(nums1)), key=lambda i: (nums0[i] != 0, -nums1[i], nums0[i]))  # all-ones first, more ones, fewer zeros
        value = 0
        for i in order:
            p = pow(2, nums1[i], mod)
            value = (value * p + p - 1) % mod  # append nums1[i] ones
            value = value * pow(2, nums0[i], mod) % mod  # append nums0[i] zeros
        return value
