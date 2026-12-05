class Solution:
    def longestValidSubstring(self, word: str, forbidden: List[str]) -> int:
        bad = set(forbidden)
        best = left = 0
        for right in range(len(word)):
            for start in range(right, max(left, right - 9) - 1, -1):  # endings of length 1..10
                if word[start:right + 1] in bad:
                    left = start + 1  # the window must not contain this forbidden piece
                    break
            best = max(best, right - left + 1)
        return best
