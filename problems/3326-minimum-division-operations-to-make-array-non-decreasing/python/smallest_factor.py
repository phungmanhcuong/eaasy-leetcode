class Solution:
    def minOperations(self, nums: List[int]) -> int:
        top = max(nums)
        spf = list(range(top + 1))  # smallest prime factor
        for i in range(2, isqrt(top) + 1):
            if spf[i] == i:
                for j in range(i * i, top + 1, i):
                    if spf[j] == j:
                        spf[j] = i
        a = nums[:]
        ops = 0
        for i in range(len(a) - 2, -1, -1):  # the last number never needs to shrink
            if a[i] > a[i + 1]:
                a[i] = spf[a[i]]  # one operation: x / (greatest proper divisor)
                ops += 1
                if a[i] > a[i + 1]:
                    return -1  # cannot get any smaller
        return ops
