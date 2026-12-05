class Solution:
    def numberOfGoodPartitions(self, nums: List[int]) -> int:
        last = {x: i for i, x in enumerate(nums)}  # the last index of each value
        cuts = reach = 0  # reach: the current piece must go at least this far
        for i in range(len(nums) - 1):
            reach = max(reach, last[nums[i]])
            if reach == i:
                cuts += 1  # a free cut after i
        return pow(2, cuts, 1_000_000_007)  # each free cut: cut or not
