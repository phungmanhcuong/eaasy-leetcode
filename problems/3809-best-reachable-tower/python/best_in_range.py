class Solution:
    def bestTower(self, towers: List[List[int]], center: List[int], radius: int) -> List[int]:
        cx, cy = center
        reach = [(-q, x, y) for x, y, q in towers if abs(x - cx) + abs(y - cy) <= radius]
        if not reach:
            return [-1, -1]
        _, x, y = min(reach)  # highest quality, then smallest coordinates
        return [x, y]
