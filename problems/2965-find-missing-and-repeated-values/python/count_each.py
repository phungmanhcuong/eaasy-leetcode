class Solution:
    def findMissingAndRepeatedValues(self, grid: List[List[int]]) -> List[int]:
        n2 = len(grid) ** 2
        count = Counter(v for row in grid for v in row)
        repeated = next(v for v in range(1, n2 + 1) if count[v] == 2)
        missing = next(v for v in range(1, n2 + 1) if count[v] == 0)
        return [repeated, missing]
