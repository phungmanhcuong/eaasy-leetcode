class Solution:
    def isInterleave(self, s1: str, s2: str, s3: str) -> bool:
        m, n = len(s1), len(s2)
        if m + n != len(s3):
            return False
        # ok[j]: the first i letters of s1 and the first j of s2 can form the first i + j letters of s3
        ok = [False] * (n + 1)
        for i in range(m + 1):
            for j in range(n + 1):
                if i == 0 and j == 0:
                    ok[j] = True
                    continue
                want = s3[i + j - 1]
                from_s1 = i > 0 and ok[j] and s1[i - 1] == want  # ok[j] still holds row i - 1
                from_s2 = j > 0 and ok[j - 1] and s2[j - 1] == want
                ok[j] = from_s1 or from_s2
        return ok[n]
