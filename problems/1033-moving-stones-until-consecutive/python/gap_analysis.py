class Solution:
    def numMovesStones(self, a: int, b: int, c: int) -> List[int]:
        x, y, z = sorted((a, b, c))
        most = z - x - 2  # every free cell between the ends can be used for one move
        if z - x == 2:
            fewest = 0  # already consecutive
        elif y - x <= 2 or z - y <= 2:
            fewest = 1  # two stones are adjacent, or one cell apart: one move finishes
        else:
            fewest = 2  # move each end stone next to the middle one
        return [fewest, most]
