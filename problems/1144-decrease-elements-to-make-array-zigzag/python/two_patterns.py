class Solution:
    def movesToMakeZigzag(self, nums: List[int]) -> int:
        n = len(nums)

        def cost(parity: int) -> int:
            """Moves needed so that every index of the given parity is strictly below both neighbours."""
            moves = 0
            for i in range(parity, n, 2):
                lowest = min(nums[i - 1] if i > 0 else inf, nums[i + 1] if i + 1 < n else inf)
                if nums[i] >= lowest:
                    moves += nums[i] - lowest + 1  # lower it to one below the smaller neighbour
            return moves

        return min(cost(0), cost(1))
