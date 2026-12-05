class Solution:
    def minimumOperations(self, num: str) -> int:
        n = len(num)
        best = n - 1 if "0" in num else n  # keep a single 0, or delete everything
        for first, last in ("00", "25", "50", "75"):
            j = num.rfind(last)  # the last digit, as far right as possible
            if j <= 0:
                continue
            i = num.rfind(first, 0, j)  # the digit before it, also as far right as possible
            if i >= 0:
                best = min(best, (n - j - 1) + (j - i - 1))  # digits after j and between i and j
        return best
