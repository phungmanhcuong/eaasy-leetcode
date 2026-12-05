class Solution:
    def countTriplets(self, nums: List[int]) -> int:
        pairs = Counter(a & b for a in nums for b in nums)  # value of nums[i] & nums[j] -> ordered pairs
        return sum(count for c in nums for value, count in pairs.items() if value & c == 0)
