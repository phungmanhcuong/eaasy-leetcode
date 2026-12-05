class Solution:
    def minimizeTheDifference(self, mat: List[List[int]], target: int) -> int:
        sums = {0}
        for row in mat:
            new = {s + x for s in sums for x in row}
            over = [s for s in new if s > target]
            # sums at or below the target all stay; above it only the smallest can ever matter
            sums = {s for s in new if s <= target} | ({min(over)} if over else set())
        return min(abs(s - target) for s in sums)
