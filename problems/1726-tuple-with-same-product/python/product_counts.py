class Solution:
    def tupleSameProduct(self, nums: List[int]) -> int:
        pairs = Counter(a * b for a, b in combinations(nums, 2))  # product -> how many pairs give it
        return sum(8 * c * (c - 1) // 2 for c in pairs.values())  # choose 2 pairs, 8 orders each
