class Solution:
    def minDeletionSize(self, strs: List[str]) -> int:
        n = len(strs)
        resolved = [False] * (n - 1)  # resolved[i]: row i is already strictly before row i + 1
        deletions = 0
        for column in zip(*strs):
            if any(not resolved[i] and column[i] > column[i + 1] for i in range(n - 1)):
                deletions += 1  # breaks a pair that is still tied: the column has to go
                continue
            for i in range(n - 1):
                if column[i] < column[i + 1]:
                    resolved[i] = True  # later columns no longer matter for this pair
        return deletions
