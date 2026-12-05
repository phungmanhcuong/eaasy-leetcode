class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        for row in matrix:
            if row[0] > target:
                break  # rows start with rising values: no later row can contain the target
            if row[-1] < target:
                continue  # this row is entirely too small
            i = bisect_left(row, target)
            if i < len(row) and row[i] == target:
                return True
        return False
