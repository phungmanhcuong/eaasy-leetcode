class Solution:
    def findPeaks(self, mountain: List[int]) -> List[int]:
        m = mountain
        return [i for i in range(1, len(m) - 1) if m[i - 1] < m[i] > m[i + 1]]  # the ends are never peaks
