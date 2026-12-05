class Solution:
    def findDisappearedNumbers(self, nums: List[int], lower: int, upper: int) -> List[List[int]]:
        seen = set(nums)
        res, start = [], None  # start of the current missing run
        for v in range(lower, upper + 2):
            missing = v <= upper and v not in seen
            if missing and start is None:
                start = v
            elif not missing and start is not None:
                res.append([start, v - 1])  # the run just ended
                start = None
        return res
