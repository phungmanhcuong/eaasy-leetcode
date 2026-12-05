class Solution:
    def findGoodStrings(self, n: int, s1: str, s2: str, evil: str) -> int:
        mod = 1_000_000_007
        m = len(evil)
        fail = [0] * m  # KMP prefix function of evil
        for i in range(1, m):
            k = fail[i - 1]
            while k and evil[i] != evil[k]:
                k = fail[k - 1]
            if evil[i] == evil[k]:
                k += 1
            fail[i] = k
        letters = "abcdefghijklmnopqrstuvwxyz"
        nxt = [[0] * 26 for _ in range(m)]  # matched length of evil after adding a letter
        for k in range(m):
            for c, ch in enumerate(letters):
                j = k
                while j and evil[j] != ch:
                    j = fail[j - 1]
                nxt[k][c] = j + 1 if evil[j] == ch else 0

        # ways[(low, high, matched)] for the positions processed so far; low/high: still equal to s1/s2
        ways = {(True, True, 0): 1}
        for pos in range(n):
            new = defaultdict(int)
            for (low, high, matched), count in ways.items():
                start = ord(s1[pos]) - 97 if low else 0
                end = ord(s2[pos]) - 97 if high else 25
                for c in range(start, end + 1):
                    k = nxt[matched][c]
                    if k == m:
                        continue  # evil appeared
                    key = (low and c == start, high and c == end, k)
                    new[key] = (new[key] + count) % mod
            ways = new
        return sum(ways.values()) % mod
