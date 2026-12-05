class Solution:
    def checkString(self, s: str) -> bool:
        return "ba" not in s  # a b followed by an a is the only way to break the order
