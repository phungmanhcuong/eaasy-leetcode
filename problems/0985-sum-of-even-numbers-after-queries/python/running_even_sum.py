class Solution:
    def sumEvenAfterQueries(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        a = nums[:]
        even_sum = sum(x for x in a if x % 2 == 0)
        res = []
        for value, index in queries:
            if a[index] % 2 == 0:
                even_sum -= a[index]  # the old value leaves the sum
            a[index] += value
            if a[index] % 2 == 0:
                even_sum += a[index]  # the new value enters it
            res.append(even_sum)
        return res
