class Solution:
    def validMountainArray(self, arr: List[int]) -> bool:
        n = len(arr)
        left, right = 0, n - 1
        while left + 1 < n and arr[left] < arr[left + 1]:
            left += 1  # climbs from the left
        while right > 0 and arr[right - 1] > arr[right]:
            right -= 1  # climbs from the right
        return 0 < left == right < n - 1
