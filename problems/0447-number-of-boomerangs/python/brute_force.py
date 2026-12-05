class Solution:
    def numberOfBoomerangs(self, points: List[List[int]]) -> int:
        def dist(a: List[int], b: List[int]) -> int:
            return (a[0] - b[0]) ** 2 + (a[1] - b[1]) ** 2

        n = len(points)
        return sum(
            1
            for i in range(n)
            for j in range(n)
            for k in range(n)
            if i != j and i != k and j != k and dist(points[i], points[j]) == dist(points[i], points[k])
        )
