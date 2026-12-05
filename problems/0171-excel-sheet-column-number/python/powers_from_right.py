class Solution:
    def titleToNumber(self, columnTitle: str) -> int:
        res = 0
        power = 1  # 26^k for the k-th letter from the right
        for c in reversed(columnTitle):
            res += (ord(c) - ord("A") + 1) * power
            power *= 26
        return res
