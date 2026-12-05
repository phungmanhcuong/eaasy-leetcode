class Solution:
    def countRectangles(self, rectangles: List[List[int]], points: List[List[int]]) -> List[int]:
        by_height = [[] for _ in range(101)]  # height -> sorted lengths
        for length, height in rectangles:
            by_height[height].append(length)
        for lengths in by_height:
            lengths.sort()
        return [sum(len(by_height[h]) - bisect_left(by_height[h], x) for h in range(y, 101))  # tall enough
                for x, y in points]
