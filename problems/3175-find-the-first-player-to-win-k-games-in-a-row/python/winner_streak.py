class Solution:
    def findWinningPlayer(self, skills: List[int], k: int) -> int:
        winner, streak = 0, 0
        for i in range(1, len(skills)):
            if skills[i] > skills[winner]:
                winner, streak = i, 1  # the new player wins this game
            else:
                streak += 1
            if streak == k:
                return winner
        return winner  # the strongest player; it wins every game from now on
