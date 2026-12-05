class Solution:
    def partitionArray(self, nums: List[int], k: int) -> bool:
        n = len(nums)
        return n % k == 0 and max(Counter(nums).values()) <= n // k  # one copy per group at most
