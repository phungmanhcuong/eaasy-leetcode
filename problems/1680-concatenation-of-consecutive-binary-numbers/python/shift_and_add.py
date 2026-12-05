class Solution:
    def concatenatedBinary(self, n: int) -> int:
        mod = 1_000_000_007
        result = 0
        for i in range(1, n + 1):
            result = ((result << i.bit_length()) | i) % mod  # make room for i's bits, then write them
        return result
