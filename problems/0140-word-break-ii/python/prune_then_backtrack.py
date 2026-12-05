class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> List[str]:
        n = len(s)
        words = set(wordDict)
        # good[i]: the suffix s[i:] can be segmented (problem 139, computed from the back)
        good = [False] * (n + 1)
        good[n] = True
        for i in range(n - 1, -1, -1):
            good[i] = any(good[j] and s[i:j] in words for j in range(i + 1, n + 1))
        res = []
        parts = []

        def build(start: int) -> None:
            if start == n:
                res.append(" ".join(parts))
                return
            for end in range(start + 1, n + 1):
                if good[end] and s[start:end] in words:  # only steps that can still finish
                    parts.append(s[start:end])
                    build(end)
                    parts.pop()

        if good[0]:
            build(0)
        return res
