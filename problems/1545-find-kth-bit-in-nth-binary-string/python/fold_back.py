class Solution:
    def findKthBit(self, n: int, k: int) -> str:
        inverted = False
        while n > 1:
            mid = 1 << (n - 1)  # S_n = S_(n-1) + "1" + reverse(invert(S_(n-1)))
            if k == mid:
                return "0" if inverted else "1"
            if k > mid:
                k = 2 * mid - k  # the mirror position in the left half ...
                inverted = not inverted  # ... whose bit is inverted
            n -= 1
        return "1" if inverted else "0"  # S_1 = "0"
