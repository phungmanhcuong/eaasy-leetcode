class Solution:
    def splitString(self, s: str) -> bool:
        def rest(start: int, want: int) -> bool:
            """Can s[start:] be cut into want, want - 1, want - 2, ...?"""
            if start == len(s):
                return True
            if want < 0:
                return False
            value = 0
            for i in range(start, len(s)):
                value = value * 10 + int(s[i])
                if value > want:
                    return False  # only grows from here
                if value == want and rest(i + 1, want - 1):
                    return True
            return False

        return any(rest(end, int(s[:end]) - 1) for end in range(1, len(s)))  # at least 2 pieces
