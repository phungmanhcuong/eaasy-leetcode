class Solution:
    def repeatedStringMatch(self, a: str, b: str) -> int:
        n, m = len(a), len(b)
        fail = [0] * m  # fail[i]: longest proper prefix of b[:i + 1] that is also its suffix
        k = 0
        for i in range(1, m):
            while k and b[i] != b[k]:
                k = fail[k - 1]
            if b[i] == b[k]:
                k += 1
            fail[i] = k
        # scan the text a a a ...; a match must start inside the first copy, so n + m characters suffice
        k = 0
        for i in range(n + m):
            c = a[i % n]
            while k and c != b[k]:
                k = fail[k - 1]
            if c == b[k]:
                k += 1
            if k == m:
                return i // n + 1  # the match ends at text position i: that many copies are needed
        return -1
