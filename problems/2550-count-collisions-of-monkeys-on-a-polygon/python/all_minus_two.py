class Solution:
    def monkeyMove(self, n: int) -> int:
        mod = 1_000_000_007
        return (pow(2, n, mod) - 2) % mod  # all minus "everyone clockwise" and "everyone counterclockwise"
