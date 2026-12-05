class Solution:
    def change(self, amount: int, coins: List[int]) -> int:
        ways = [1] + [0] * amount  # ways[a]: combinations of the coins seen so far that sum to a
        for coin in coins:  # coins outside: a combination is built in one fixed order of coin types
            for a in range(coin, amount + 1):  # upwards: the same coin may be used again
                ways[a] += ways[a - coin]
        return ways[amount]
