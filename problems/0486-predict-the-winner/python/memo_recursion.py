class Solution:
    def predictTheWinner(self, nums: List[int]) -> bool:
        @cache
        def best(i: int, j: int) -> int:
            """Best (own score - opponent's score) for the player to move when nums[i..j] remain."""
            if i == j:
                return nums[i]
            # whatever I take, the opponent then plays the same game on the rest: their advantage counts against me
            return max(nums[i] - best(i + 1, j), nums[j] - best(i, j - 1))

        return best(0, len(nums) - 1) >= 0
