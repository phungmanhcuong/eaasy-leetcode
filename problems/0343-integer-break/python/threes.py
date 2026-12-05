class Solution:
    def integerBreak(self, n: int) -> int:
        if n <= 3:
            return n - 1  # at least two parts are required: 2 = 1 + 1, 3 = 1 + 2
        threes, rest = divmod(n, 3)
        if rest == 0:
            return 3 ** threes
        if rest == 1:
            return 3 ** (threes - 1) * 4  # 3 + 1 is worse than 2 + 2
        return 3 ** threes * 2
