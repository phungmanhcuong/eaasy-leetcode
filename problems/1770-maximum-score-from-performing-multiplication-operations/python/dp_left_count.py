class Solution:
    def maximumScore(self, nums: List[int], multipliers: List[int]) -> int:
        n, m = len(nums), len(multipliers)
        best = [0] * (m + 1)  # after all m operations: nothing more to add
        for i in range(m - 1, -1, -1):  # i operations already done
            mult = multipliers[i]
            best = [
                max(mult * nums[left] + best[left + 1],  # take the front
                    mult * nums[n - 1 - (i - left)] + best[left])  # take the back
                for left in range(i + 1)  # `left` numbers already taken from the front
            ]
        return best[0]
