class Solution:
    def reverseDegree(self, s: str) -> int:
        return sum((ord("z") - ord(c) + 1) * i for i, c in enumerate(s, start=1))  # 'a' = 26 ... 'z' = 1
