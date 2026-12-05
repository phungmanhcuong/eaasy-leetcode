class Solution:
    def countValidSubstrings(self, s: str) -> int:
        n = len(s)
        last = {ch: [-1] * n for ch in "abc"}  # last[ch][i] = last index <= i holding ch, or -1
        for ch in "abc":
            seen = -1
            for i, x in enumerate(s):
                if x == ch:
                    seen = i
                last[ch][i] = seen
        total = 0
        for r in range(n):
            latest = -1  # latest start that still contains a, b, c in order
            c = last["c"][r]
            if c > 0:
                b = last["b"][c - 1]
                if b > 0:
                    latest = last["a"][b - 1]
            total += r - latest  # starts after it are valid
        return total
