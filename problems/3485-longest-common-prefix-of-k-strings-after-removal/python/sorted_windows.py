class Solution:
    def longestCommonPrefix(self, words: List[str], k: int) -> List[int]:
        n = len(words)
        if n - 1 < k:
            return [0] * n  # fewer than k words are left

        def lcp(a: str, b: str) -> int:
            i = 0
            while i < len(a) and i < len(b) and a[i] == b[i]:
                i += 1
            return i

        order = sorted(range(n), key=lambda i: words[i])
        s = [words[i] for i in order]
        w = [lcp(s[j], s[j + k - 1]) for j in range(n - k + 1)]  # windows of k sorted neighbours
        v = [lcp(s[j], s[j + k]) for j in range(n - k)]  # windows of k + 1
        pre = [0] * (len(w) + 1)  # pre[j]: max of w[0 .. j-1]
        for j, x in enumerate(w):
            pre[j + 1] = max(pre[j], x)
        suf = [0] * (len(w) + 1)  # suf[j]: max of w[j ..]
        for j in range(len(w) - 1, -1, -1):
            suf[j] = max(suf[j + 1], w[j])
        table = [v[:]]  # sparse table for range maximum over v
        step = 1
        while 2 * step <= len(v):
            prev = table[-1]
            table.append([max(prev[i], prev[i + step]) for i in range(len(prev) - step)])
            step *= 2
        res = [0] * n
        for p in range(n):  # remove the word at sorted position p
            best = 0
            if p - k + 1 > 0:
                best = max(best, pre[min(p - k + 1, len(w))])  # windows ending before p
            if p + 1 < len(w):
                best = max(best, suf[p + 1])  # windows starting after p
            lo, hi = max(0, p - k + 1), min(p - 1, len(v) - 1)  # windows of k + 1 with p strictly inside
            if lo <= hi:
                lvl = (hi - lo + 1).bit_length() - 1
                best = max(best, table[lvl][lo], table[lvl][hi - (1 << lvl) + 1])
            res[order[p]] = best
        return res
