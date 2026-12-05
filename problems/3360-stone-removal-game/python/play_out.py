class Solution:
    def canAliceWin(self, n: int) -> bool:
        take, alice_turn = 10, True
        while n >= take:  # the current player can move
            n -= take
            take -= 1
            alice_turn = not alice_turn
        return not alice_turn  # the player to move is stuck and loses
