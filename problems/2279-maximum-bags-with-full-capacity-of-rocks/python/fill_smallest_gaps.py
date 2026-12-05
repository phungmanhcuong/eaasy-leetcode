class Solution:
    def maximumBags(self, capacity: List[int], rocks: List[int], additionalRocks: int) -> int:
        full = 0
        for need in sorted(c - r for c, r in zip(capacity, rocks)):  # the easiest bags first
            if need > additionalRocks:
                break
            additionalRocks -= need
            full += 1
        return full
