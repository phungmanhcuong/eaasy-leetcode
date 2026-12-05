class Solution:
    def minimumMoney(self, transactions: List[List[int]]) -> int:
        total_loss = extra = 0  # extra: the most you might still need on top of all losses
        for cost, cashback in transactions:
            if cost > cashback:
                total_loss += cost - cashback
                extra = max(extra, cashback)  # done last among the losses: its loss is already counted
            else:
                extra = max(extra, cost)  # a gain done after every loss still needs its full cost
        return total_loss + extra
