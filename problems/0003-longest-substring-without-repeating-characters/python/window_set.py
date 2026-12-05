class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        window = set()
        best = 0
        left = 0
        for right, c in enumerate(s):
            while c in window:
                window.remove(s[left])  # shrink until c is no longer inside
                left += 1
            window.add(c)
            best = max(best, right - left + 1)
        return best
