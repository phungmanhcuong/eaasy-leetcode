class Solution:
    def countSpecialSubsequences(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        zeros = ones = twos = 0  # subsequences of the forms 0+, 0+1+, 0+1+2+
        for x in nums:
            if x == 0:
                zeros = (2 * zeros + 1) % mod  # add this 0 to any of them, or start a new one
            elif x == 1:
                ones = (2 * ones + zeros) % mod  # add to a 0+1+ one, or finish a 0+ one
            else:
                twos = (2 * twos + ones) % mod
        return twos
