class Solution:
    def minEnd(self, n: int, x: int) -> int:
        result, rest, bit = x, n - 1, 1  # rest: the value to write into the free bits
        while rest:
            if not result & bit:  # a free spot (0 in x)
                if rest & 1:
                    result |= bit
                rest >>= 1
            bit <<= 1
        return result
