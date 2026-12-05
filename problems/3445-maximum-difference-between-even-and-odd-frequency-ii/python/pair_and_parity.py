class Solution:
    def maxDifference(self, s: str, k: int) -> int:
        n = len(s)
        best = -inf
        for a in "01234":
            for b in "01234":
                if a == b:
                    continue
                ca, cb = [0] * (n + 1), [0] * (n + 1)  # counts in s[0 .. i-1]
                for i, ch in enumerate(s):
                    ca[i + 1] = ca[i] + (ch == a)
                    cb[i + 1] = cb[i] + (ch == b)
                low = [inf] * 4  # smallest ca - cb at an allowed start, by (parity a, parity b)
                l = 0
                for r in range(k, n + 1):
                    while l <= r - k and cb[l] < cb[r]:  # long enough, and b appears in (l, r]
                        key = (ca[l] & 1) * 2 + (cb[l] & 1)
                        low[key] = min(low[key], ca[l] - cb[l])
                        l += 1
                    need = ((ca[r] & 1) ^ 1) * 2 + (cb[r] & 1)  # a odd, b even inside
                    best = max(best, ca[r] - cb[r] - low[need])
        return best
