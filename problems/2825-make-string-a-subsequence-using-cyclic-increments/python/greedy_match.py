class Solution:
    def canMakeSubsequence(self, str1: str, str2: str) -> bool:
        j = 0  # next letter of str2 to match
        for c in str1:
            if j < len(str2) and str2[j] in (c, chr((ord(c) - 97 + 1) % 26 + 97)):  # c, or c after one increase
                j += 1
        return j == len(str2)
