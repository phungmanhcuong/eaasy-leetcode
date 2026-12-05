class Solution:
    def addSpaces(self, s: str, spaces: List[int]) -> str:
        parts, prev = [], 0
        for i in spaces:  # cut the string at every space position
            parts.append(s[prev:i])
            prev = i
        parts.append(s[prev:])
        return " ".join(parts)
