class Solution:
    def minCostGoodCaption(self, caption: str) -> str:
        n = len(caption)
        if n < 3:
            return ""
        s = [ord(ch) - 97 for ch in caption]
        # best[i][c][l]: least cost for positions i.. when i gets letter c and its run so far has length l (3 = 3+)
        best = [[[inf] * 4 for _ in range(26)] for _ in range(n)]
        for i in range(n - 1, -1, -1):
            if i < n - 1:
                firsts = sorted((best[i + 1][d][1], d) for d in range(26))[:2]  # two cheapest new letters
            for c in range(26):
                for l in (1, 2, 3):
                    if i == n - 1:
                        go = 0 if l == 3 else inf  # the string ends here
                    else:
                        go = best[i + 1][c][min(l + 1, 3)]  # same letter continues the run
                        if l == 3:  # a new letter may start
                            go = min(go, firsts[0][0] if firsts[0][1] != c else firsts[1][0])
                    best[i][c][l] = go + abs(s[i] - c)
        # build the answer from the left: always the smallest letter that keeps the least cost
        c = min(range(26), key=lambda d: (best[0][d][1], d))
        l, out = 1, [c]
        for i in range(1, n):
            target = best[i - 1][c][l] - abs(s[i - 1] - c)  # cost left for positions i..
            for d in range(26):
                if d == c and best[i][c][min(l + 1, 3)] == target:
                    l = min(l + 1, 3)
                    break
                if d != c and l == 3 and best[i][d][1] == target:
                    c, l = d, 1
                    break
            out.append(c)
        return "".join(chr(97 + x) for x in out)
