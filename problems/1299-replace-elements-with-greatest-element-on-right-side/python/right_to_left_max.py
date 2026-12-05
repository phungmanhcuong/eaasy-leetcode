class Solution:
    def replaceElements(self, arr: List[int]) -> List[int]:
        res = [0] * len(arr)
        max_right = -1  # largest value to the right; -1 for the last position
        for i in range(len(arr) - 1, -1, -1):
            res[i] = max_right
            max_right = max(max_right, arr[i])
        return res
