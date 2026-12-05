class Solution:
    def countKDifference(self, nums: List[int], k: int) -> int:
        seen = Counter()
        pairs = 0
        for x in nums:
            pairs += seen[x - k] + seen[x + k]  # earlier partners on either side
            seen[x] += 1
        return pairs
