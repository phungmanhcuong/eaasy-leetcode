class Solution:
    def reachNumber(self, target: int) -> int:
        t = abs(target)
        # smallest k with k (k + 1) / 2 >= t, from the integer square root
        k = (isqrt(8 * t + 1) - 1) // 2
        if k * (k + 1) // 2 < t:
            k += 1
        excess = k * (k + 1) // 2 - t
        if excess % 2 == 0:
            return k
        # the next step adds k + 1: it changes the parity only if k + 1 is odd
        return k + 1 if k % 2 == 0 else k + 2
