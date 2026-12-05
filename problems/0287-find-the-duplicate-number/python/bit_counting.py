class Solution:
    def findDuplicate(self, nums: List[int]) -> int:
        n = len(nums) - 1
        res = 0
        bit = 0
        while (1 << bit) <= n:
            in_array = sum(x >> bit & 1 for x in nums)  # numbers of the array with this bit set
            in_range = sum(i >> bit & 1 for i in range(1, n + 1))  # numbers of 1..n with this bit set
            if in_array > in_range:
                res |= 1 << bit  # the extra copies of the duplicate add to this bit
            bit += 1
        return res
