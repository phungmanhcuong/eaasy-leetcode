class Solution:
    def countOrders(self, n: int) -> int:
        ways = 1
        for i in range(2, n + 1):
            slots = 2 * i - 1  # gaps in a sequence of 2(i - 1) events
            ways = ways * slots * (slots + 1) // 2 % 1_000_000_007  # places for P_i before D_i
        return ways
