class Solution:
    def gardenNoAdj(self, n: int, paths: List[List[int]]) -> List[int]:
        neighbours = [[] for _ in range(n)]
        for a, b in paths:
            neighbours[a - 1].append(b - 1)
            neighbours[b - 1].append(a - 1)
        flower = [0] * n  # 0 = not planted yet
        for garden in range(n):
            taken = {flower[other] for other in neighbours[garden]}
            # at most three neighbours: one of the four types is free
            flower[garden] = next(t for t in (1, 2, 3, 4) if t not in taken)
        return flower
