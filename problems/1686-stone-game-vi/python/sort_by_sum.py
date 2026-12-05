class Solution:
    def stoneGameVI(self, aliceValues: List[int], bobValues: List[int]) -> int:
        # a stone is worth its value to you plus what it would have been worth to the other player
        order = sorted(range(len(aliceValues)), key=lambda i: -(aliceValues[i] + bobValues[i]))
        diff = sum(aliceValues[i] if turn % 2 == 0 else -bobValues[i] for turn, i in enumerate(order))
        return (diff > 0) - (diff < 0)  # 1 Alice wins, -1 Bob wins, 0 tie
