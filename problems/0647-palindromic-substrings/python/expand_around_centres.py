class Solution:
    def countSubstrings(self, s: str) -> int:
        n = len(s)
        count = 0
        for centre in range(n):
            for lo, hi in ((centre, centre), (centre, centre + 1)):  # odd length, then even length
                while lo >= 0 and hi < n and s[lo] == s[hi]:
                    count += 1  # each successful widening is one more palindrome
                    lo -= 1
                    hi += 1
        return count
