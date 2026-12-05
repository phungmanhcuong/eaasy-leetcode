class Solution:
    def takeCharacters(self, s: str, k: int) -> int:
        outside = Counter(s)  # letters NOT in the middle window (the ones we take)
        if any(outside[c] < k for c in "abc"):
            return -1  # not enough letters even if we take everything
        best = left = 0  # best: longest middle we can leave untouched
        for right, c in enumerate(s):
            outside[c] -= 1  # this letter moves into the middle
            while outside[c] < k:
                outside[s[left]] += 1  # too few left outside: shrink the middle
                left += 1
            best = max(best, right - left + 1)
        return len(s) - best
