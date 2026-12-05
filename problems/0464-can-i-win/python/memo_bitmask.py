class Solution:
    def canIWin(self, maxChoosableInteger: int, desiredTotal: int) -> bool:
        if desiredTotal <= 0:
            return True
        n = maxChoosableInteger
        if n * (n + 1) // 2 < desiredTotal:
            return False  # even all numbers together do not reach the total: nobody wins

        @cache
        def wins(used: int, remaining: int) -> bool:
            """Can the player to move force a win when the numbers in `used` are gone and `remaining` is needed?"""
            for x in range(n, 0, -1):
                bit = 1 << (x - 1)
                if not used & bit:
                    # win at once, or move to a position that is lost for the opponent
                    if x >= remaining or not wins(used | bit, remaining - x):
                        return True
            return False

        return wins(0, desiredTotal)
