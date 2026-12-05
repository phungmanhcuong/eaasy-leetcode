class Solution:
    def toLowerCase(self, s: str) -> str:
        # the two alphabets are 32 apart in ASCII
        return "".join(chr(ord(c) + 32) if "A" <= c <= "Z" else c for c in s)
