class Solution:
    def minRange(self, a: int, b: int, c: int) -> int:
        none = max(a, b, c) - min(a, b, c)  # no move
        return min(none, max(b, c), max(a, c), max(a, b))  # one move: the range is the larger number kept
