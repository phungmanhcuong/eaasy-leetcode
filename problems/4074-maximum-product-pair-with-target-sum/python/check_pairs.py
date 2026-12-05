class Solution:
    def maxProductPair(self, nums: List[int], target: int) -> List[int]:
        best, best_product = [-1, -1], None
        for i, a in enumerate(nums):
            for j, b in enumerate(nums):
                if i != j and a + b == target and a > b and (best_product is None or a * b > best_product):
                    best, best_product = [i, j], a * b
        return best
