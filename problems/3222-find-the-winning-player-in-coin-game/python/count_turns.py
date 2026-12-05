class Solution:
    def winningPlayer(self, x: int, y: int) -> str:
        turns = min(x, y // 4)  # each turn uses one 75-coin and four 10-coins
        return "Alice" if turns % 2 else "Bob"  # the player who cannot move loses
