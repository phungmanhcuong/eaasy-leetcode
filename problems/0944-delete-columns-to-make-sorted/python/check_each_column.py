class Solution:
    def minDeletionSize(self, strs: List[str]) -> int:
        # zip(*strs) yields the columns; a column must go when it differs from its sorted version
        return sum(any(a > b for a, b in zip(col, col[1:])) for col in zip(*strs))
