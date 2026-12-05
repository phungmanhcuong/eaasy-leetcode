class Solution:
    def totalMoney(self, n: int) -> int:
        return sum(d // 7 + d % 7 + 1 for d in range(n))  # week number plus day of the week, starting at 1
