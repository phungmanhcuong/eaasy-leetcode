class Solution:
    def maximumValueSum(self, nums: List[int], k: int, edges: List[List[int]]) -> int:
        total = sum(max(x, x ^ k) for x in nums)
        flips = sum(1 for x in nums if x ^ k > x)  # how many nodes gain from being flipped
        smallest_loss = min(abs(x - (x ^ k)) for x in nums)  # cheapest way to fix an odd count
        # flips must come in pairs; with an odd count, one node takes its worse value
        return total if flips % 2 == 0 else total - smallest_loss
