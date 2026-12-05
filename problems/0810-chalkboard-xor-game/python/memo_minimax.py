class Solution:
    def xorGame(self, nums: List[int]) -> bool:
        n = len(nums)

        @cache
        def wins(mask: int) -> bool:
            """Does the player to move win with the numbers in mask still on the board?"""
            total = 0
            for i in range(n):
                if mask >> i & 1:
                    total ^= nums[i]
            if total == 0:
                return True  # the XOR is 0 at the start of the turn (also when the board is empty)
            # erasing nums[i] must not make the XOR 0 (that loses at once), and must leave the opponent losing
            return any(mask >> i & 1 and total ^ nums[i] != 0 and not wins(mask & ~(1 << i)) for i in range(n))

        return wins((1 << n) - 1)
