class Solution:
    def minOperations(self, s: str) -> int:
        rest = [ord(c) - 97 for c in s if c != "a"]
        return 26 - min(rest) if rest else 0  # steps from the smallest letter around to 'a'
