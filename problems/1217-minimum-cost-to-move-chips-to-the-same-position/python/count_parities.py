class Solution:
    def minCostToMoveChips(self, position: List[int]) -> int:
        odd = sum(p % 2 for p in position)
        return min(odd, len(position) - odd)  # move the smaller parity class onto the other, one step each
