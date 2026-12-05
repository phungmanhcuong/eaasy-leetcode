class Solution:
    def smallestGoodBase(self, n: str) -> str:
        num = int(n)
        # more ones mean a smaller base: try the lengths from the largest possible (base 2) down to 3
        for ones in range(num.bit_length(), 2, -1):
            lo, hi = 2, num
            while lo <= hi:
                mid = (lo + hi) // 2
                total = (mid ** ones - 1) // (mid - 1)  # 1 + mid + ... + mid^(ones-1), exact with big integers
                if total == num:
                    return str(mid)
                if total < num:
                    lo = mid + 1
                else:
                    hi = mid - 1
        return str(num - 1)  # "11" in base n - 1 always works
