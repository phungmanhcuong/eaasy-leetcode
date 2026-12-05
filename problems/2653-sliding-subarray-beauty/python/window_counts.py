class Solution:
    def getSubarrayBeauty(self, nums: List[int], k: int, x: int) -> List[int]:
        count = [0] * 101  # count[v + 50]: copies of v in the window
        res = []
        for i, v in enumerate(nums):
            count[v + 50] += 1
            if i >= k:
                count[nums[i - k] + 50] -= 1  # this number left the window
            if i >= k - 1:
                seen, beauty = 0, 0
                for w in range(-50, 0):  # only negative numbers count
                    seen += count[w + 50]
                    if seen >= x:
                        beauty = w  # the x-th smallest negative number
                        break
                res.append(beauty)
        return res
