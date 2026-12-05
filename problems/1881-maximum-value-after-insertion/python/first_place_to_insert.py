class Solution:
    def maxValue(self, n: str, x: int) -> str:
        d = str(x)
        negative = n[0] == "-"
        i = 1 if negative else 0
        # positive: put x before a smaller digit; negative: before a larger digit (smaller absolute value)
        while i < len(n) and (n[i] <= d if negative else n[i] >= d):
            i += 1
        return n[:i] + d + n[i:]
