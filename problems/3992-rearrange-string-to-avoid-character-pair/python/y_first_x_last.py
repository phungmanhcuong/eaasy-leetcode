class Solution:
    def rearrangeString(self, s: str, x: str, y: str) -> str:
        rest = "".join(c for c in s if c != x and c != y)
        return y * s.count(y) + rest + x * s.count(x)  # every y comes before every x
