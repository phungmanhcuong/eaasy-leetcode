class Solution:
    def countWays(self, nums: List[int]) -> int:
        a = sorted(nums)
        n = len(a)
        ways = 0
        for k in range(n + 1):  # choose the k smallest
            chosen_happy = k == 0 or a[k - 1] < k  # everyone chosen needs fewer than k
            others_happy = k == n or a[k] > k  # everyone left out needs more than k
            ways += chosen_happy and others_happy
        return ways
