class Solution:
    def maximumLengthSubstring(self, s: str) -> int:
        count = Counter()
        best = left = 0
        for right, c in enumerate(s):
            count[c] += 1
            while count[c] > 2:  # a third copy: shrink from the left
                count[s[left]] -= 1
                left += 1
            best = max(best, right - left + 1)
        return best
