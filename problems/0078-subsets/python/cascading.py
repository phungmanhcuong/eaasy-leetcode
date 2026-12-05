class Solution:
    def subsets(self, nums: List[int]) -> List[List[int]]:
        res = [[]]  # the subsets of nothing: just the empty set
        for x in nums:
            res += [subset + [x] for subset in res]  # every subset so far, once more with x added
        return res
