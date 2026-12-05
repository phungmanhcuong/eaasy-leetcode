class Solution:
    def minOperations(self, nums: List[int], queries: List[int]) -> List[int]:
        a = sorted(nums)
        n = len(a)
        prefix = list(accumulate(a, initial=0))
        res = []
        for q in queries:
            k = bisect_left(a, q)  # how many numbers are below q
            below = q * k - prefix[k]  # raise these up to q
            above = (prefix[n] - prefix[k]) - q * (n - k)  # lower these down to q
            res.append(below + above)
        return res
