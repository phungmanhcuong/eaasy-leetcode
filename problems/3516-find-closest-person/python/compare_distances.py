class Solution:
    def findClosest(self, x: int, y: int, z: int) -> int:
        a, b = abs(x - z), abs(y - z)
        return 1 if a < b else 2 if b < a else 0  # same speed: the shorter distance wins
