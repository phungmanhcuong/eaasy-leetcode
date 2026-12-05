class Solution:
    def findSpecialInteger(self, arr: List[int]) -> int:
        step = len(arr) // 4
        for i in range(len(arr) - step):
            if arr[i] == arr[i + step]:
                return arr[i]  # step + 1 equal values in a row: more than a quarter
        return arr[0]  # not reached for valid input
