class Solution:
    def countCoveredBuildings(self, n: int, buildings: List[List[int]]) -> int:
        min_y, max_y = defaultdict(lambda: inf), defaultdict(lambda: -inf)  # by x: lowest and highest y
        min_x, max_x = defaultdict(lambda: inf), defaultdict(lambda: -inf)  # by y: lowest and highest x
        for x, y in buildings:
            min_y[x], max_y[x] = min(min_y[x], y), max(max_y[x], y)
            min_x[y], max_x[y] = min(min_x[y], x), max(max_x[y], x)
        return sum(1 for x, y in buildings
                   if min_y[x] < y < max_y[x] and min_x[y] < x < max_x[y])  # a building on all four sides
