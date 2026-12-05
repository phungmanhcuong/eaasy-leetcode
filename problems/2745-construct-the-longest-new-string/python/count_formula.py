class Solution:
    def longestString(self, x: int, y: int, z: int) -> int:
        pieces = 2 * min(x, y) + (x != y) + z  # AA and BB take turns; all AB fit
        return pieces * 2  # each piece has 2 letters
