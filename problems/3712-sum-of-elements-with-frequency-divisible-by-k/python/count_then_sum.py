class Solution:
    def sumDivisibleByK(self, nums: List[int], k: int) -> int:
        return sum(v * c for v, c in Counter(nums).items() if c % k == 0)  # every copy counts
