class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        ones = twos = 0  # bit set in ones / twos: this position has been seen 1 / 2 times (modulo 3)
        for x in nums:
            ones = (ones ^ x) & ~twos  # 0 -> 1 on a set bit, unless the position is in state "2"
            twos = (twos ^ x) & ~ones  # 1 -> 2, and 2 -> 0
        return ones
