class Solution:
    def deleteGreatestValue(self, grid: List[List[int]]) -> int:
        rows = [sorted(r) for r in grid]  # round k removes the k-th largest of each row
        return sum(max(col) for col in zip(*rows))  # the largest removed in each round
