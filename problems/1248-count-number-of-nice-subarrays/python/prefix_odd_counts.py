class Solution:
    def numberOfSubarrays(self, nums: List[int], k: int) -> int:
        seen = Counter({0: 1})  # number of odd values in a prefix -> how many prefixes
        odd = count = 0
        for x in nums:
            odd += x & 1
            count += seen[odd - k]  # each such earlier prefix starts a subarray with exactly k odds
            seen[odd] += 1
        return count
