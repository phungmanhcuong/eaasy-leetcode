class Solution:
    def relativeSortArray(self, arr1: List[int], arr2: List[int]) -> List[int]:
        count = Counter(arr1)
        res = []
        for x in arr2:  # first the values of arr2, in its order
            res.extend([x] * count.pop(x))
        for x in sorted(count):  # then whatever is left, ascending
            res.extend([x] * count[x])
        return res
