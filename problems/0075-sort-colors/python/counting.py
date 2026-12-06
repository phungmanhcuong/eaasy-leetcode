class Solution:
    def sortColors(self, nums: List[int]) -> None:
        count = [0, 0, 0]
        for x in nums:
            count[x] += 1
        i = 0
        for colour in range(3):
            for _ in range(count[colour]):
                nums[i] = colour  # overwrite in place: no second list
                i += 1
