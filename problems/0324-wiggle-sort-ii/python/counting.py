class Solution:
    def wiggleSort(self, nums: List[int]) -> None:
        count = [0] * 5001  # values are 0..5000
        for x in nums:
            count[x] += 1
        v = 5000
        # the largest values go to the odd positions (the peaks), then the rest to the even positions (the valleys)
        for start in (1, 0):
            for i in range(start, len(nums), 2):
                while count[v] == 0:
                    v -= 1
                nums[i] = v
                count[v] -= 1
