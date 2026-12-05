class Solution:
    def maxCount(self, m: int, n: int, ops: List[List[int]]) -> int:
        rows = min([m] + [a for a, _ in ops])  # only the first a rows receive an increment
        cols = min([n] + [b for _, b in ops])
        return rows * cols  # the top-left block that every operation covered
