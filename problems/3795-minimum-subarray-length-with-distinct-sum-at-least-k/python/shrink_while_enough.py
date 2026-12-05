class Solution:
    def minLength(self, nums: List[int], k: int) -> int:
        count = Counter()
        distinct_sum = left = 0
        best = inf
        for right, x in enumerate(nums):
            count[x] += 1
            if count[x] == 1:
                distinct_sum += x  # a new value
            while distinct_sum >= k:  # shrink while it still works
                best = min(best, right - left + 1)
                count[nums[left]] -= 1
                if count[nums[left]] == 0:
                    distinct_sum -= nums[left]  # its last copy left
                left += 1
        return -1 if best == inf else best
