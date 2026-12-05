class Solution:
    def trimMean(self, arr: List[int]) -> float:
        a = sorted(arr)
        cut = len(a) // 20  # 5% from each end (the length is a multiple of 20)
        middle = a[cut : len(a) - cut]
        return sum(middle) / len(middle)
