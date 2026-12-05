class Solution:
    def prefixesDivBy5(self, nums: List[int]) -> List[bool]:
        res = []
        remainder = 0  # value of the prefix modulo 5
        for bit in nums:
            remainder = (remainder * 2 + bit) % 5  # keeps the number small however long the prefix is
            res.append(remainder == 0)
        return res
