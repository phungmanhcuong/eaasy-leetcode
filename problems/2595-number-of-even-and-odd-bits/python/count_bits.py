class Solution:
    def evenOddBit(self, n: int) -> List[int]:
        res = [0, 0]  # 1s at even positions, 1s at odd positions
        pos = 0
        while n:
            res[pos % 2] += n & 1
            n >>= 1
            pos += 1
        return res
