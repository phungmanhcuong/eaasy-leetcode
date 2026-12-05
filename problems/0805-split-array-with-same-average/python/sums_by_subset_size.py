class Solution:
    def splitArraySameAverage(self, nums: List[int]) -> bool:
        n, total = len(nums), sum(nums)
        half = n // 2  # one of the two parts has at most n // 2 elements
        # a part of k elements would need the integer sum total * k / n
        if not any(total * k % n == 0 for k in range(1, half + 1)):
            return False
        sums = [set() for _ in range(half + 1)]  # sums[k]: sums reachable with exactly k elements
        sums[0].add(0)
        for x in nums:
            for k in range(half, 0, -1):  # downwards: each element is used once
                sums[k].update(s + x for s in sums[k - 1])
        return any(total * k % n == 0 and total * k // n in sums[k] for k in range(1, half + 1))
