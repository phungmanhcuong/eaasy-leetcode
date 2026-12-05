class Solution:
    def subarraysDivByK(self, nums: List[int], k: int) -> int:
        seen = [0] * k  # seen[r]: prefixes so far whose sum has remainder r
        seen[0] = 1  # the empty prefix
        remainder = count = 0
        for x in nums:
            remainder = (remainder + x) % k  # Python's % is already non-negative for k > 0
            count += seen[remainder]  # each earlier prefix with the same remainder gives a divisible subarray
            seen[remainder] += 1
        return count
