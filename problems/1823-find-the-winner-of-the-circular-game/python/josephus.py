class Solution:
    def findTheWinner(self, n: int, k: int) -> int:
        winner = 0  # the winner's position (from 0) in a circle of 1 friend
        for size in range(2, n + 1):
            winner = (winner + k) % size  # after the first removal the circle restarts k places further on
        return winner + 1  # friends are numbered from 1
