class Solution:
    def maxCoins(self, piles: List[int]) -> int:
        p = sorted(piles)
        # Bob gets the n/3 smallest piles; from the rest, you get every second pile (the second largest each round)
        return sum(p[len(p) // 3 :: 2])
