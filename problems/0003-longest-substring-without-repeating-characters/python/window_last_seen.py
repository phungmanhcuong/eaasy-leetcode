class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        last = {}  # character -> its latest index
        best = 0
        left = 0  # the window is s[left..right]
        for right, c in enumerate(s):
            if c in last and last[c] >= left:
                left = last[c] + 1  # jump past the previous c; older positions are outside the window
            best = max(best, right - left + 1)
            last[c] = right
        return best
