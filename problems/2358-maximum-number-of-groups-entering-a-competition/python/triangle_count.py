class Solution:
    def maximumGroups(self, grades: List[int]) -> int:
        n, k = len(grades), 0
        while (k + 1) * (k + 2) // 2 <= n:  # groups of sizes 1..k+1 still fit
            k += 1
        return k
