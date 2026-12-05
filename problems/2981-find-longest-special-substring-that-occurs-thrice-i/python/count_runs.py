class Solution:
    def maximumLength(self, s: str) -> int:
        count = Counter()
        for i in range(len(s)):
            j = i
            while j < len(s) and s[j] == s[i]:  # one repeated letter
                count[s[i:j + 1]] += 1
                j += 1
        return max((len(t) for t, c in count.items() if c >= 3), default=-1)
