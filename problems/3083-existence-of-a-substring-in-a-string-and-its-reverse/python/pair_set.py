class Solution:
    def isSubstringPresent(self, s: str) -> bool:
        pairs = {s[i:i + 2] for i in range(len(s) - 1)}
        return any(p[::-1] in pairs for p in pairs)  # this piece also appears in the reversed string
