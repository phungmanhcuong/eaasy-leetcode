class Solution:
    def minOperations(self, grid: List[List[int]], x: int) -> int:
        values = sorted(v for row in grid for v in row)
        if any((v - values[0]) % x for v in values):
            return -1  # steps of x can never make these equal
        median = values[len(values) // 2]  # the meeting value with the fewest total steps
        return sum(abs(v - median) // x for v in values)
