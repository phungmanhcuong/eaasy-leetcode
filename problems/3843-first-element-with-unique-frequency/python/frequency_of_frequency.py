class Solution:
    def firstUniqueFreq(self, nums: List[int]) -> int:
        count = Counter(nums)
        same_count = Counter(count.values())  # count -> how many values have it
        for x in nums:
            if same_count[count[x]] == 1:
                return x  # no other value appears this often
        return -1
