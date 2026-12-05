class Solution:
    def numberOfChild(self, n: int, k: int) -> int:
        t = k % (2 * (n - 1))  # one full round trip brings it back to child 0
        return t if t < n else 2 * (n - 1) - t  # going out, or coming back
