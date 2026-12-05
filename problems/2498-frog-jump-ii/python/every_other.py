class Solution:
    def maxJump(self, stones: List[int]) -> int:
        best = stones[1] - stones[0]  # with two stones the frog jumps straight there and back
        for i in range(2, len(stones)):
            best = max(best, stones[i] - stones[i - 2])  # jumps skip exactly one stone
        return best
