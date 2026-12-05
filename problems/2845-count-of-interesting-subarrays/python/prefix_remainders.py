class Solution:
    def countInterestingSubarrays(self, nums: List[int], modulo: int, k: int) -> int:
        seen = Counter({0: 1})  # prefix count % modulo -> how many prefixes (the empty one too)
        p = total = 0  # p: how many numbers so far have nums[i] % modulo == k
        for x in nums:
            p += x % modulo == k
            total += seen[(p - k) % modulo]  # an earlier prefix with this remainder works
            seen[p % modulo] += 1
        return total
