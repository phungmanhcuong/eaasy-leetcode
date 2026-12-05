class Solution:
    def beautifulIndices(self, s: str, a: str, b: str, k: int) -> List[int]:
        def starts(p: str) -> List[int]:
            """Every start of p in s, found with KMP."""
            fail = [0] * len(p)
            j = 0
            for i in range(1, len(p)):
                while j and p[i] != p[j]:
                    j = fail[j - 1]
                if p[i] == p[j]:
                    j += 1
                fail[i] = j
            res, j = [], 0
            for i, c in enumerate(s):
                while j and c != p[j]:
                    j = fail[j - 1]
                if c == p[j]:
                    j += 1
                if j == len(p):
                    res.append(i - len(p) + 1)
                    j = fail[j - 1]
            return res

        pa, pb = starts(a), starts(b)
        res, j = [], 0
        for i in pa:
            while j < len(pb) and pb[j] < i - k:
                j += 1  # too far to the left for this i (and every later i)
            if j < len(pb) and pb[j] <= i + k:
                res.append(i)
        return res
