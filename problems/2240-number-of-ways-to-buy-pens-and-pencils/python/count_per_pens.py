class Solution:
    def waysToBuyPensPencils(self, total: int, cost1: int, cost2: int) -> int:
        # for each number of pens: 0 up to the most pencils the rest can buy
        return sum((total - pens * cost1) // cost2 + 1 for pens in range(total // cost1 + 1))
