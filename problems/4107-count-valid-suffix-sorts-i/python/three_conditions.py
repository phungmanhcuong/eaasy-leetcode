class Solution:
    def countSuffix(self, nums: List[int], target: List[int]) -> int:
        n = len(nums)
        prefix_equal = [True] * (n + 1)  # nums[:i] equals target[:i]
        for i in range(n):
            prefix_equal[i + 1] = prefix_equal[i] and nums[i] == target[i]
        diff = Counter()  # count in nums[i:] minus count in target[i:]
        unequal = 0  # values whose counts differ
        non_increasing, count = True, 0
        for i in range(n - 1, -1, -1):
            if i + 1 < n and target[i] < target[i + 1]:
                non_increasing = False  # target[i:] is no longer non-increasing
            for v, d in ((nums[i], 1), (target[i], -1)):
                before = diff[v] != 0
                diff[v] += d
                unequal += (diff[v] != 0) - before
            if prefix_equal[i] and non_increasing and unequal == 0:
                count += 1
        return count
