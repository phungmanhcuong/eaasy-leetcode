class Solution:
    def reverseByType(self, s: str) -> str:
        letters = [c for c in s if c.isalpha()]
        others = [c for c in s if not c.isalpha()]
        return "".join(letters.pop() if c.isalpha() else others.pop() for c in s)  # take from the end
