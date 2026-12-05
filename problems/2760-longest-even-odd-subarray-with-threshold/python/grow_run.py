class Solution:
    def longestAlternatingSubarray(self, nums: List[int], threshold: int) -> int:
        best = run = 0  # run: length of the good run ending here
        for i, x in enumerate(nums):
            if x > threshold:
                run = 0
            elif run and x % 2 != nums[i - 1] % 2:
                run += 1  # parity alternates: the run goes on
            else:
                run = 1 if x % 2 == 0 else 0  # a new run may start only at an even number
            best = max(best, run)
        return best
