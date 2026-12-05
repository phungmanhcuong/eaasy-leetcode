class Solution:
    def minOperations(self, nums: List[int]) -> int:
        a = nums[:]
        ops = 0
        for i in range(len(a) - 2):
            if a[i] == 0:  # only the window starting here can still fix a[i]
                for j in range(i, i + 3):
                    a[j] ^= 1
                ops += 1
        return ops if a[-1] == 1 and a[-2] == 1 else -1
