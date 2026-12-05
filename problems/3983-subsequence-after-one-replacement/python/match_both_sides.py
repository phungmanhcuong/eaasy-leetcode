class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n, m = len(s), len(t)
        pre = [0] * (n + 1)  # s[:i] fits inside t[:pre[i]]; m + 1 = does not fit
        j = 0
        for i, c in enumerate(s):
            while j < m and t[j] != c:
                j += 1
            if j >= m:
                for r in range(i + 1, n + 1):
                    pre[r] = m + 1
                break
            j += 1
            pre[i + 1] = j
        suf = [m] * (n + 1)  # s[i:] fits inside t[suf[i]:]; -1 = does not fit
        j = m - 1
        for i in range(n - 1, -1, -1):
            while j >= 0 and t[j] != s[i]:
                j -= 1
            if j < 0:
                for r in range(i, -1, -1):
                    suf[r] = -1
                break
            suf[i] = j
            j -= 1
        if pre[n] <= m:
            return True  # already a subsequence
        # replace s[i]: needs one free letter of t between the two parts
        return any(pre[i] <= m and suf[i + 1] >= 0 and pre[i] < suf[i + 1] for i in range(n))
