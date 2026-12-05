class Solution:
    def isBoomerang(self, points: List[List[int]]) -> bool:
        (x0, y0), (x1, y1), (x2, y2) = points
        # zero: the two edge vectors are parallel (or one of them is the zero vector)
        return (x1 - x0) * (y2 - y0) - (y1 - y0) * (x2 - x0) != 0
