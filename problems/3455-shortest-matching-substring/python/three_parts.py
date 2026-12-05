class Solution:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        a, b, c = p.split("*")

        def starts(part: str) -> List[int]:
            """Every start index where part occurs in s (every index for an empty part), via KMP."""
            if not part:
                return list(range(len(s) + 1))
            fail = [0] * len(part)  # longest proper border of part[0..i]
            k = 0
            for i in range(1, len(part)):
                while k and part[i] != part[k]:
                    k = fail[k - 1]
                if part[i] == part[k]:
                    k += 1
                fail[i] = k
            res, k = [], 0
            for i, ch in enumerate(s):
                while k and ch != part[k]:
                    k = fail[k - 1]
                if ch == part[k]:
                    k += 1
                if k == len(part):
                    res.append(i - k + 1)
                    k = fail[k - 1]
            return res

        at, bt, ct = starts(a), starts(b), starts(c)
        best = inf
        for j in bt:
            x = bisect_right(at, j - len(a)) - 1  # the latest A that ends before B starts
            y = bisect_left(ct, j + len(b))  # the earliest C that starts after B ends
            if x >= 0 and y < len(ct):
                best = min(best, ct[y] + len(c) - at[x])
        return -1 if best == inf else best
