class Solution:
    def maxProduct(self, n: int) -> int:
        d = sorted(map(int, str(n)))
        return d[-1] * d[-2]  # the two largest digits
