class Solution:
    def shortestCommonSupersequence(self, str1: str, str2: str) -> str:
        m, n = len(str1), len(str2)
        lcs = [[0] * (n + 1) for _ in range(m + 1)]  # lcs[i][j]: LCS length of the first i and first j characters
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if str1[i - 1] == str2[j - 1]:
                    lcs[i][j] = lcs[i - 1][j - 1] + 1
                else:
                    lcs[i][j] = max(lcs[i - 1][j], lcs[i][j - 1])
        out = []  # built from the end
        i, j = m, n
        while i > 0 and j > 0:
            if str1[i - 1] == str2[j - 1]:
                out.append(str1[i - 1])  # shared: written once for both strings
                i -= 1
                j -= 1
            elif lcs[i - 1][j] >= lcs[i][j - 1]:
                i -= 1
                out.append(str1[i])  # dropping this character of str1 keeps the LCS
            else:
                j -= 1
                out.append(str2[j])
        out.extend(reversed(str1[:i]))
        out.extend(reversed(str2[:j]))
        return "".join(reversed(out))
