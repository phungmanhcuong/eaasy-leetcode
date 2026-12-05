class Solution:
    def sumOfGoodSubsequences(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        count, total = Counter(), Counter()  # per ending value: how many, and the sum of their sums
        for x in nums:
            c = (1 + count[x - 1] + count[x + 1]) % mod  # alone, or extend a neighbour value
            s = (total[x - 1] + total[x + 1] + c * x) % mod  # x adds to each of them
            count[x] = (count[x] + c) % mod
            total[x] = (total[x] + s) % mod
        return sum(total.values()) % mod
