class Solution:
    def countNonDecreasingSubarrays(self, nums: List[int], k: int) -> int:
        blocks = deque()  # blocks of the window, left to right: [running-max value, size]
        cost = count = 0  # cost: steps needed to make the window non-decreasing
        r = len(nums) - 1
        for l in range(len(nums) - 1, -1, -1):
            lead, size = nums[l], 1
            while blocks and blocks[0][0] <= lead:  # nums[l] is now the running max of this block
                value, s = blocks.popleft()
                cost += (lead - value) * s
                size += s
            blocks.appendleft([lead, size])
            while cost > k:  # drop nums[r] from the right
                cost -= blocks[-1][0] - nums[r]
                blocks[-1][1] -= 1
                if blocks[-1][1] == 0:
                    blocks.pop()
                r -= 1
            count += r - l + 1  # every right end from l to r works
        return count
