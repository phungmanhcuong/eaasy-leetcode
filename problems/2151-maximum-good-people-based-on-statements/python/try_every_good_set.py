class Solution:
    def maximumGood(self, statements: List[List[int]]) -> int:
        n = len(statements)
        best = 0
        for good in range(1 << n):  # a guess of who is good
            size = bin(good).count("1")
            if size <= best:
                continue
            if all(statements[i][j] in (2, good >> j & 1)  # a good person never lies; bad people may say anything
                   for i in range(n) if good >> i & 1 for j in range(n)):
                best = size
        return best
