class Solution:
    def smallestRepunitDivByK(self, k: int) -> int:
        if k % 2 == 0 or k % 5 == 0:
            return -1  # a number ending in 1 is odd and not a multiple of 5
        remainder = 0
        for length in range(1, k + 1):
            remainder = (remainder * 10 + 1) % k  # append one more digit 1
            if remainder == 0:
                return length
        return -1  # not reached for k coprime to 10
