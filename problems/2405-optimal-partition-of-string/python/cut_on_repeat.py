class Solution:
    def partitionString(self, s: str) -> int:
        parts, seen = 1, set()  # seen: letters of the current part
        for c in s:
            if c in seen:
                parts += 1  # this letter would repeat: start a new part here
                seen.clear()
            seen.add(c)
        return parts
