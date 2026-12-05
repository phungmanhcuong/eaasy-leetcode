class Solution:
    def minDeletionSize(self, strs: List[str]) -> int:
        m = len(strs[0])
        longest = [1] * m  # longest[j]: most columns that can be kept with column j as the last one
        for j in range(m):
            for i in range(j):
                # column j may come directly after column i iff no row decreases from i to j
                if longest[i] + 1 > longest[j] and all(row[i] <= row[j] for row in strs):
                    longest[j] = longest[i] + 1
        return m - max(longest)
