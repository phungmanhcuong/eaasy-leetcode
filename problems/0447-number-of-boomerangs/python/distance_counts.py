class Solution:
    def numberOfBoomerangs(self, points: List[List[int]]) -> int:
        total = 0
        for mx, my in points:  # the point i of the tuple (i, j, k)
            at_distance = Counter((x - mx) ** 2 + (y - my) ** 2 for x, y in points)  # squared distances
            # ordered pairs (j, k) among the k points at each distance
            total += sum(k * (k - 1) for k in at_distance.values())
        return total
