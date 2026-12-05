class Solution:
    def equalPairs(self, grid: List[List[int]]) -> int:
        rows = Counter(map(tuple, grid))
        return sum(rows[col] for col in zip(*grid))  # every equal row makes a pair with this column
