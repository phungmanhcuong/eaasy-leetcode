class Solution:
    def beautifulSubarrays(self, nums: List[int]) -> int:
        seen = Counter({0: 1})  # prefix XOR -> how many times so far
        x = count = 0
        for v in nums:
            x ^= v
            count += seen[x]  # equal prefixes enclose a subarray with XOR 0
            seen[x] += 1
        return count
