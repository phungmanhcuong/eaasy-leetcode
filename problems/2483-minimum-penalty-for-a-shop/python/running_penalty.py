class Solution:
    def bestClosingTime(self, customers: str) -> int:
        penalty = best = best_hour = 0  # penalty relative to closing at hour 0
        for i, c in enumerate(customers):
            penalty += -1 if c == "Y" else 1  # staying open through hour i
            if penalty < best:  # strictly better: keeps the earliest hour on ties
                best, best_hour = penalty, i + 1
        return best_hour
