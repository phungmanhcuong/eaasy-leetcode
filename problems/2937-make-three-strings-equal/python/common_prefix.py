class Solution:
    def findMinimumOperations(self, s1: str, s2: str, s3: str) -> int:
        common = 0
        while common < min(len(s1), len(s2), len(s3)) and s1[common] == s2[common] == s3[common]:
            common += 1
        if common == 0:
            return -1  # the first letters differ, and they can never be deleted
        return len(s1) + len(s2) + len(s3) - 3 * common  # delete everything after the prefix
