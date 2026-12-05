class Solution:
    def canSortArray(self, nums: List[int]) -> bool:
        prev_max = -inf  # largest number of the previous run
        for _, run in groupby(nums, key=lambda x: bin(x).count("1")):  # one run of equal bit counts
            run = list(run)
            if min(run) < prev_max:
                return False  # this run would have to move past the previous one
            prev_max = max(run)
        return True
