class Solution:
    def bestCoordinate(self, towers: List[List[int]], radius: int) -> List[int]:
        best, best_quality = [0, 0], 0
        for x in range(51):  # in increasing order, so ties keep the smallest point
            for y in range(51):
                quality = 0
                for tx, ty, q in towers:
                    d = sqrt((tx - x) ** 2 + (ty - y) ** 2)
                    if d <= radius:
                        quality += int(q / (1 + d))  # rounded down
                if quality > best_quality:
                    best, best_quality = [x, y], quality
        return best
