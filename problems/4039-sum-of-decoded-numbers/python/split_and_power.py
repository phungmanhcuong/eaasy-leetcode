class Solution:
    def sumDecoded(self, nums: List[int]) -> int:
        mod = 10**9 + 7
        total = 0
        for v in nums:
            width, d = v % 10, str(v // 10)
            x, y = int(d[:width]), int(d[width:])  # the first `width` digits, then the rest
            total = (total + pow(x, y, mod)) % mod
        return total
