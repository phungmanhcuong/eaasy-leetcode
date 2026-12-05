class Solution:
    def maxAlternatingSum(self, nums: List[int]) -> int:
        # for subarrays ending at the current element: (deletion used?) x (element added / subtracted)
        add0 = sub0 = add1 = sub1 = -inf
        p_add0 = p_sub0 = -inf  # no-deletion states one element earlier
        best = -inf
        for x in nums:
            n_add0 = max(x, sub0 + x)  # start here, or follow a subtracted element
            n_sub0 = add0 - x
            n_add1 = max(sub1 + x, p_sub0 + x)  # the deletion was earlier, or delete the element just before
            n_sub1 = max(add1 - x, p_add0 - x)
            p_add0, p_sub0 = add0, sub0
            add0, sub0, add1, sub1 = n_add0, n_sub0, n_add1, n_sub1
            best = max(best, add0, sub0, add1, sub1)
        return best
