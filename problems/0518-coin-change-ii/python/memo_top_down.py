class Solution:
    def change(self, amount: int, coins: List[int]) -> int:
        @cache
        def count(i: int, left: int) -> int:
            """Combinations that sum to `left` using only the coins from index i on."""
            if left == 0:
                return 1
            if i == len(coins):
                return 0
            res = count(i + 1, left)  # no (more) coins of this type
            if coins[i] <= left:
                res += count(i, left - coins[i])  # one more coin of this type; the type stays available
            return res

        return count(0, amount)
