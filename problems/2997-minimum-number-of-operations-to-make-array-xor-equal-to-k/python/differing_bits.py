class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        x = k
        for v in nums:
            x ^= v  # bits still left over are the ones that differ from k
        return bin(x).count("1")  # one flip per differing bit
