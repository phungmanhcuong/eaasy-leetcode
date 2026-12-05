class Solution:
    def relocateMarbles(self, nums: List[int], moveFrom: List[int], moveTo: List[int]) -> List[int]:
        occupied = set(nums)
        for a, b in zip(moveFrom, moveTo):
            occupied.discard(a)  # all marbles there move together
            occupied.add(b)
        return sorted(occupied)
