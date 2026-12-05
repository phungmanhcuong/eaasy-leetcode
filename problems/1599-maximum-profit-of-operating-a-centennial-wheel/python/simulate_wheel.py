class Solution:
    def minOperationsMaxProfit(self, customers: List[int], boardingCost: int, runningCost: int) -> int:
        waiting = profit = best_profit = rotation = 0
        best_rotation = -1
        while rotation < len(customers) or waiting:
            if rotation < len(customers):
                waiting += customers[rotation]  # new arrivals before this rotation
            board = min(4, waiting)
            waiting -= board
            profit += board * boardingCost - runningCost
            rotation += 1
            if profit > best_profit:  # strictly better: the earliest best rotation is kept
                best_profit, best_rotation = profit, rotation
        return best_rotation
