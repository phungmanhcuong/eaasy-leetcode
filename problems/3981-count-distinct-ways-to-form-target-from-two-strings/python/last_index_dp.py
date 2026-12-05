class Solution:
    def interleaveCharacters(self, word1: str, word2: str, target: str) -> int:
        mod = 10**9 + 7
        l1, l2 = len(word1), len(word2)
        ways = [[0] * (l2 + 1) for _ in range(l1 + 1)]  # a: last word1 index + 1, b: last word2 index + 1 (0 = none)
        ways[0][0] = 1
        for ch in target:
            nxt = [[0] * (l2 + 1) for _ in range(l1 + 1)]
            for b in range(l2 + 1):  # take this letter from word1
                run = 0  # ways with last word1 index before a2
                for a2 in range(l1):
                    run = (run + ways[a2][b]) % mod
                    if word1[a2] == ch:
                        nxt[a2 + 1][b] = (nxt[a2 + 1][b] + run) % mod
            for a in range(l1 + 1):  # take this letter from word2
                run, row, out = 0, ways[a], nxt[a]
                for b2 in range(l2):
                    run = (run + row[b2]) % mod
                    if word2[b2] == ch:
                        out[b2 + 1] = (out[b2 + 1] + run) % mod
            ways = nxt
        return sum(ways[a][b] for a in range(1, l1 + 1) for b in range(1, l2 + 1)) % mod  # used both words
