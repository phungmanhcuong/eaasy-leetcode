class Solution:
    def smallestTrimmedNumbers(self, nums: List[str], queries: List[List[int]]) -> List[int]:
        res = []
        for k, trim in queries:
            # same length, so comparing the text compares the numbers; ties go to the smaller index
            order = sorted(range(len(nums)), key=lambda i: (nums[i][-trim:], i))
            res.append(order[k - 1])
        return res
