class Solution:
    def repeatedCharacter(self, s: str) -> str:
        seen = set()
        for c in s:
            if c in seen:
                return c  # its second copy is the first second copy of any letter
            seen.add(c)
        return ""
