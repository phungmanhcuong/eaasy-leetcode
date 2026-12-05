class Solution:
    def minSwaps(self, nums: List[int]) -> int:
        n = len(nums)
        order = sorted(range(n), key=lambda i: (sum(map(int, str(nums[i]))), nums[i]))
        seen = [False] * n
        cycles = 0
        for i in range(n):
            if not seen[i]:
                cycles += 1
                j = i
                while not seen[j]:  # follow where each spot's number comes from
                    seen[j] = True
                    j = order[j]
        return n - cycles  # each cycle of length L needs L - 1 swaps
