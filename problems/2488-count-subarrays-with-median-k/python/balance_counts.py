class Solution:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        p = nums.index(k)  # the subarray must contain k
        left = Counter({0: 1})  # balance of nums[i..p-1] -> how many starts i
        bal = 0
        for x in reversed(nums[:p]):
            bal += 1 if x > k else -1
            left[bal] += 1
        count = bal = 0
        for j in range(p, len(nums)):
            if j > p:
                bal += 1 if nums[j] > k else -1
            count += left[-bal] + left[1 - bal]  # total balance 0 (odd length) or 1 (even length)
        return count
