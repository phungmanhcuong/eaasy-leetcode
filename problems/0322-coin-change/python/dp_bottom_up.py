class Solution:
    def coinChange(self, coins: List[int], amount: int) -> int:
        unreachable = amount + 1  # more coins than any real answer (which is at most amount)
        fewest = [0] + [unreachable] * amount  # fewest[a]: fewest coins that sum to a
        for coin in coins:  # coin-by-coin order: the same table, filled with faster inner loops
            for a in range(coin, amount + 1):
                if fewest[a - coin] + 1 < fewest[a]:
                    fewest[a] = fewest[a - coin] + 1
        return -1 if fewest[amount] == unreachable else fewest[amount]
