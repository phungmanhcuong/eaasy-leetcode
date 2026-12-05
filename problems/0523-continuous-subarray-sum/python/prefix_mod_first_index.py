class Solution:
    def checkSubarraySum(self, nums: List[int], k: int) -> bool:
        first_index = {0: 0}  # prefix remainder -> earliest prefix length with it (0: the empty prefix)
        rem = 0
        for i, x in enumerate(nums):
            rem = (rem + x) % k  # remainder of the prefix of length i + 1
            first = first_index.setdefault(rem, i + 1)
            # the same remainder at prefix lengths `first` and i + 1: the elements between sum to a multiple of k
            if i + 1 - first >= 2:
                return True
        return False
