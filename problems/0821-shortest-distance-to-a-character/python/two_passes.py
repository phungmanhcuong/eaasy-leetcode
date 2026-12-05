class Solution:
    def shortestToChar(self, s: str, c: str) -> List[int]:
        n = len(s)
        res = [0] * n
        last = -n  # position of the nearest c seen so far; far away at the beginning
        for i in range(n):
            if s[i] == c:
                last = i
            res[i] = i - last  # distance to the nearest c on the left
        last = 2 * n
        for i in range(n - 1, -1, -1):
            if s[i] == c:
                last = i
            res[i] = min(res[i], last - i)  # ... or on the right, whichever is closer
        return res
