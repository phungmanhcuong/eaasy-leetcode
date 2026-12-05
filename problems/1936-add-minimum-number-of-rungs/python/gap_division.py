class Solution:
    def addRungs(self, rungs: List[int], dist: int) -> int:
        added, prev = 0, 0  # prev starts at the floor
        for r in rungs:
            added += (r - prev - 1) // dist  # rungs needed so no step is longer than dist
            prev = r
        return added
