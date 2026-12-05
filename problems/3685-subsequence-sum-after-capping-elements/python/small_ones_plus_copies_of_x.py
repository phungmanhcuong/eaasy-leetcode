class Solution:
    def subsequenceSumAfterCapping(self, nums: List[int], k: int) -> List[bool]:
        n = len(nums)
        a = sorted(nums)
        mask = (1 << (k + 1)) - 1
        reach = 1  # bit s: sum s is reachable with the numbers below the cap
        res, p = [], 0
        for x in range(1, n + 1):
            while p < n and a[p] < x:  # this number is not capped any more
                reach |= (reach << a[p]) & mask
                p += 1
            capped = n - p  # these all count as x
            res.append(any(reach >> (k - j * x) & 1 for j in range(capped + 1) if j * x <= k))  # j copies of x
        return res
