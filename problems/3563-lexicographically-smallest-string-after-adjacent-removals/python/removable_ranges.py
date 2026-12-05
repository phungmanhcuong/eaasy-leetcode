class Solution:
    def lexicographicallySmallestString(self, s: str) -> str:
        n = len(s)
        pair = lambda a, b: abs(ord(a) - ord(b)) in (1, 25)  # neighbours in the alphabet, 'a' and 'z' too
        gone = [[False] * (n + 1) for _ in range(n + 1)]  # gone[i][j]: s[i..j-1] can be removed completely
        for i in range(n + 1):
            gone[i][i] = True  # the empty range
        for length in range(2, n + 1, 2):
            for i in range(n - length + 1):
                j = i + length
                gone[i][j] = any(pair(s[i], s[k]) and gone[i + 1][k] and gone[k + 1][j]
                                 for k in range(i + 1, j, 2))  # s[i] pairs with s[k]
        best = [""] * (n + 1)  # best[i]: smallest string you can make from s[i..]
        for i in range(n - 1, -1, -1):
            options = [s[i] + best[i + 1]]  # keep s[i]
            options += [best[j] for j in range(i + 2, n + 1, 2) if gone[i][j]]  # remove s[i..j-1]
            best[i] = min(options)
        return best[0]
