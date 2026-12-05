class Solution:
    def largestEven(self, s: str) -> str:
        last = s.rfind("2")  # the number must end with a 2
        return s[:last + 1] if last != -1 else ""
