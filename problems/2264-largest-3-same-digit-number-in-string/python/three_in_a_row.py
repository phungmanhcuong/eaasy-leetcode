class Solution:
    def largestGoodInteger(self, num: str) -> str:
        found = [a * 3 for a, b, c in zip(num, num[1:], num[2:]) if a == b == c]
        return max(found, default="")  # same length, so text order = number order
