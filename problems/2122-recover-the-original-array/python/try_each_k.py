class Solution:
    def recoverArray(self, nums: List[int]) -> List[int]:
        nums = sorted(nums)
        for j in range(1, len(nums)):
            gap = nums[j] - nums[0]  # a guess for 2k: the smallest number pairs with nums[j]
            if gap == 0 or gap % 2:
                continue
            left = Counter(nums)
            res = []
            for x in nums:
                if left[x] == 0:
                    continue  # already used as someone's higher partner
                left[x] -= 1  # x is the lowest unused: it must be an "original - k"
                if left[x + gap] == 0:
                    break
                left[x + gap] -= 1
                res.append(x + gap // 2)
            if len(res) * 2 == len(nums):
                return res
        return []
