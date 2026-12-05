class Solution:
    def predictTheWinner(self, nums: List[int]) -> bool:
        n = len(nums)
        # diff[j]: for the current left end i, the best (own score - opponent's score) on nums[i..j]
        diff = [0] * n
        for i in range(n - 1, -1, -1):
            diff[i] = nums[i]  # one number left: take it
            for j in range(i + 1, n):
                # take the left end and face diff of [i+1..j] (still in diff[j]),
                # or take the right end and face diff of [i..j-1] (already updated in diff[j-1])
                diff[j] = max(nums[i] - diff[j], nums[j] - diff[j - 1])
        return diff[n - 1] >= 0
