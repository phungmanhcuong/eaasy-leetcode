class Solution:
    def countBlackBlocks(self, m: int, n: int, coordinates: List[List[int]]) -> List[int]:
        black = Counter()  # top-left corner of a block -> black cells in it
        for x, y in coordinates:
            for r in (x - 1, x):
                for c in (y - 1, y):
                    if 0 <= r < m - 1 and 0 <= c < n - 1:  # a block that contains this cell
                        black[(r, c)] += 1
        res = [0] * 5
        for k in black.values():
            res[k] += 1
        res[0] = (m - 1) * (n - 1) - len(black)  # all other blocks are white
        return res
