class Solution:
    def countBinarySubstrings(self, s: str) -> int:
        n = len(s)
        count = 0
        for i in range(n - 1):
            if s[i] == s[i + 1]:
                continue  # not a boundary between two runs
            lo, hi = i, i + 1
            # grow while the left side keeps s[i] and the right side keeps s[i + 1]
            while lo >= 0 and hi < n and s[lo] == s[i] and s[hi] == s[i + 1]:
                count += 1
                lo -= 1
                hi += 1
        return count
