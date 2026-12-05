class Solution:
    def longestCommonPrefix(self, words: List[str]) -> List[int]:
        n = len(words)
        if n < 3:
            return [0] * n  # at most one word is left

        def lcp(a: str, b: str) -> int:
            i = 0
            while i < len(a) and i < len(b) and a[i] == b[i]:
                i += 1
            return i

        pair = [lcp(words[j], words[j + 1]) for j in range(n - 1)]  # neighbour pairs
        pre = [0] * n  # pre[j]: max of pair[0 .. j-1]
        for j in range(n - 1):
            pre[j + 1] = max(pre[j], pair[j])
        suf = [0] * (n + 1)  # suf[j]: max of pair[j ..]
        for j in range(n - 2, -1, -1):
            suf[j] = max(suf[j + 1], pair[j])
        res = []
        for i in range(n):
            best = pre[i - 1] if i - 1 >= 1 else 0  # pairs ending before word i - 1
            if i + 1 <= n - 2:
                best = max(best, suf[i + 1])  # pairs starting after word i
            if 0 < i < n - 1:
                best = max(best, lcp(words[i - 1], words[i + 1]))  # the new pair
            res.append(best)
        return res
