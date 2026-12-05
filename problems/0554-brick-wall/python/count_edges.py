class Solution:
    def leastBricks(self, wall: List[List[int]]) -> int:
        edges_at = Counter()  # distance from the left -> rows with a brick edge there
        for row in wall:
            pos = 0
            for width in row[:-1]:  # not the last brick: its right edge is the wall's border
                pos += width
                edges_at[pos] += 1
        # rows without an edge on the best line are the ones crossed
        return len(wall) - max(edges_at.values(), default=0)
