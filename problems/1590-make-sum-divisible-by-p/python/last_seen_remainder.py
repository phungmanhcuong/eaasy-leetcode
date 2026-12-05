class Solution:
    def minSubarray(self, nums: List[int], p: int) -> int:
        need = sum(nums) % p  # the removed part must have this remainder
        if need == 0:
            return 0
        last = {0: -1}  # prefix remainder -> the latest index it appeared
        prefix = 0
        best = len(nums)
        for i, x in enumerate(nums):
            prefix = (prefix + x) % p
            j = last.get((prefix - need) % p)  # an earlier prefix with this remainder
            if j is not None:
                best = min(best, i - j)  # remove nums[j+1..i]
            last[prefix] = i
        return -1 if best == len(nums) else best  # removing everything is not allowed
