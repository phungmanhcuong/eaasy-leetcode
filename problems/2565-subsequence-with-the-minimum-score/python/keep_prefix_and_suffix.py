class Solution:
    def minimumScore(self, s: str, t: str) -> int:
        n, m = len(s), len(t)
        suf = [0] * (m + 1)  # suf[j]: the latest place in s where t[j:] can start (-1 if never)
        suf[m] = n
        p = n - 1
        for j in range(m - 1, -1, -1):
            while p >= 0 and s[p] != t[j]:
                p -= 1
            suf[j] = p  # -1 when t[j:] does not fit at all
            if p >= 0:
                p -= 1
        j = 0  # the first kept letter of the suffix part
        while j < m and suf[j] < 0:
            j += 1
        best = j  # keep no prefix: remove t[0..j-1]
        pos = 0  # the place in s just after matching t[:i]
        for i in range(m):
            while pos < n and s[pos] != t[i]:
                pos += 1
            if pos == n:
                break  # t[:i + 1] does not fit any more
            pos += 1  # t[:i + 1] matched; it ends before pos
            j = max(j, i + 1)  # the suffix must start after the prefix
            while j < m and suf[j] < pos:
                j += 1  # the suffix must start in s after the prefix ends
            best = min(best, j - (i + 1))  # removed t[i + 1 .. j - 1]
        return max(best, 0)
