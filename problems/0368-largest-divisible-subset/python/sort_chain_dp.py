class Solution:
    def largestDivisibleSubset(self, nums: List[int]) -> List[int]:
        a = sorted(nums)
        n = len(a)
        length = [1] * n  # length[i]: size of the largest chain whose largest element is a[i]
        prev = [-1] * n  # the element before a[i] in that chain
        for i in range(n):
            for j in range(i):
                if a[i] % a[j] == 0 and length[j] + 1 > length[i]:
                    length[i] = length[j] + 1  # a multiple of the chain's largest element, hence of all of them
                    prev[i] = j
        i = max(range(n), key=length.__getitem__)
        res = []
        while i != -1:
            res.append(a[i])
            i = prev[i]
        return res[::-1]
