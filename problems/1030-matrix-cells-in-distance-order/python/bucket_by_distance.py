class Solution:
    def allCellsDistOrder(self, rows: int, cols: int, rCenter: int, cCenter: int) -> List[List[int]]:
        buckets = [[] for _ in range(rows + cols)]  # the largest distance (to a corner) is below rows + cols
        for r in range(rows):
            for c in range(cols):
                buckets[abs(r - rCenter) + abs(c - cCenter)].append([r, c])
        return [cell for bucket in buckets for cell in bucket]
