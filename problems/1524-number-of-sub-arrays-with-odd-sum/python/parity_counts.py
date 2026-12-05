class Solution:
    def numOfSubarrays(self, arr: List[int]) -> int:
        seen = [1, 0]  # how many prefixes so far had an even / odd sum (the empty prefix is even)
        prefix = count = 0
        for x in arr:
            prefix = (prefix + x) % 2
            count += seen[1 - prefix]  # a subarray is odd when its two ends have different parity
            seen[prefix] += 1
        return count % 1_000_000_007
