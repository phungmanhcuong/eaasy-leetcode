class Solution:
    def sumDistance(self, nums: List[int], s: str, d: int) -> int:
        pos = sorted(x + (d if c == "R" else -d) for x, c in zip(nums, s))  # bouncing = passing through
        total = before = 0  # before: sum of the positions to the left
        for i, p in enumerate(pos):
            total += p * i - before  # distances to every robot on the left
            before += p
        return total % 1_000_000_007
