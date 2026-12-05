class Solution:
    def canWinNim(self, n: int) -> bool:
        # win[k]: can the player to move win with i - 1 - k stones? Start at i = 1: 0, -1, -2 stones.
        win = [False, False, False]  # 0 stones is lost for the player to move
        for i in range(1, n + 1):
            # a position is winning if some move leads to a position that is losing for the opponent
            cur = (not win[0]) or (i >= 2 and not win[1]) or (i >= 3 and not win[2])
            win = [cur, win[0], win[1]]
        return win[0]
