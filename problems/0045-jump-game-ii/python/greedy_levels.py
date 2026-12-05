class Solution:
    def jump(self, nums: List[int]) -> int:
        jumps = 0
        end = 0  # the last index reachable with `jumps` jumps
        farthest = 0  # the last index reachable with one more jump
        for i in range(len(nums) - 1):  # the last index needs no jump out of it
            farthest = max(farthest, i + nums[i])
            if i == end:  # every index of this level is used: one more jump is needed
                jumps += 1
                end = farthest
        return jumps
