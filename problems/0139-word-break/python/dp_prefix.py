class Solution:
    def wordBreak(self, s: str, wordDict: List[str]) -> bool:
        words = set(wordDict)
        longest = max(map(len, wordDict))
        n = len(s)
        ok = [False] * (n + 1)  # ok[i]: the first i characters can be segmented
        ok[0] = True  # the empty prefix
        for i in range(1, n + 1):
            # the last word is s[j:i]; it cannot be longer than the longest dictionary word
            for j in range(i - 1, max(0, i - longest) - 1, -1):
                if ok[j] and s[j:i] in words:
                    ok[i] = True
                    break
        return ok[n]
