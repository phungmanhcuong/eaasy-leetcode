class Solution:
    def findAnagrams(self, s: str, p: str) -> List[int]:
        m = len(p)
        if len(s) < m:
            return []
        need = [0] * 26
        window = [0] * 26
        for i in range(m):
            need[ord(p[i]) - 97] += 1
            window[ord(s[i]) - 97] += 1
        res = [0] if window == need else []
        for right in range(m, len(s)):
            window[ord(s[right]) - 97] += 1
            window[ord(s[right - m]) - 97] -= 1
            if window == need:
                res.append(right - m + 1)
        return res
