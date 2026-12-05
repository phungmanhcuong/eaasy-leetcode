class Solution:
    def clumsy(self, n: int) -> int:
        if n <= 2:
            return n
        if n == 3:
            return 6  # 3 * 2 / 1
        if n == 4:
            return 7  # 4 * 3 / 2 + 1
        return n + (1, 2, 2, -1)[n % 4]
