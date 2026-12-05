class Solution:
    def getMaxRepetitions(self, s1: str, n1: int, s2: str, n2: int) -> int:
        j = 0
        count = 0
        for _ in range(n1):
            for c in s1:
                if c == s2[j]:
                    j += 1
                    if j == len(s2):
                        j = 0
                        count += 1  # one more s2 found as a subsequence
        return count // n2
