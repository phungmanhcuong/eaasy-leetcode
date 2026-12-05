class Solution:
    def removeOccurrences(self, s: str, part: str) -> str:
        out = []
        k = len(part)
        for c in s:
            out.append(c)
            if len(out) >= k and "".join(out[-k:]) == part:
                del out[-k:]  # removing it may join new letters into another `part`
        return "".join(out)
