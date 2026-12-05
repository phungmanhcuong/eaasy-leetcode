class Solution:
    def numberOfSubsequences(self, nums: List[int]) -> int:
        n = len(nums)

        def key(a: int, b: int):
            g = gcd(a, b)
            return a // g, b // g  # the fraction a / b in lowest terms

        pairs = Counter()  # reduced nums[p] / nums[q] -> how many (p, q)
        count = 0
        for r in range(4, n - 2):
            q = r - 2  # the newest q that leaves a gap before r
            for p in range(q - 1):
                pairs[key(nums[p], nums[q])] += 1
            for s in range(r + 2, n):
                count += pairs[key(nums[s], nums[r])]  # nums[s] / nums[r] must match
        return count
