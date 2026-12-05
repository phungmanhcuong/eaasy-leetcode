class Solution:
    def minimumIndex(self, capacity: List[int], itemSize: int) -> int:
        best = -1
        for i, c in enumerate(capacity):
            if c >= itemSize and (best == -1 or c < capacity[best]):
                best = i  # fits, and strictly smaller (so ties keep the first)
        return best
