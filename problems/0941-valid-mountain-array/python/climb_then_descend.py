class Solution:
    def validMountainArray(self, arr: List[int]) -> bool:
        n = len(arr)
        i = 0
        while i + 1 < n and arr[i] < arr[i + 1]:
            i += 1  # climb
        if i == 0 or i == n - 1:
            return False  # the peak may not be the first or the last element
        while i + 1 < n and arr[i] > arr[i + 1]:
            i += 1  # descend
        return i == n - 1
