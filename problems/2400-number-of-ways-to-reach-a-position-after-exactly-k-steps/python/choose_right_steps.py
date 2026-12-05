class Solution:
    def numberOfWays(self, startPos: int, endPos: int, k: int) -> int:
        d = abs(endPos - startPos)
        if d > k or (k + d) % 2:
            return 0  # too far, or the wrong parity
        return comb(k, (k + d) // 2) % 1_000_000_007  # which of the k steps go the right way
