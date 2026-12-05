class Solution:
    def minimumAbsDifference(self, arr: List[int]) -> List[List[int]]:
        a = sorted(arr)
        smallest = min(y - x for x, y in zip(a, a[1:]))
        return [[x, y] for x, y in zip(a, a[1:]) if y - x == smallest]
