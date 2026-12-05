class Solution:
    def findDiagonalOrder(self, nums: List[List[int]]) -> List[int]:
        diagonals = defaultdict(list)  # row + col -> elements on that diagonal
        for r in range(len(nums) - 1, -1, -1):  # bottom row first: lower rows come first on a diagonal
            for c, x in enumerate(nums[r]):
                diagonals[r + c].append(x)
        return [x for d in sorted(diagonals) for x in diagonals[d]]
