class Solution:
    def findLengthOfShortestSubarray(self, arr: List[int]) -> int:
        n = len(arr)
        right = n - 1
        while right > 0 and arr[right - 1] <= arr[right]:
            right -= 1  # arr[right:] is the longest sorted suffix
        if right == 0:
            return 0  # already sorted
        best = right  # remove everything before the suffix
        for left in range(n):
            if left and arr[left] < arr[left - 1]:
                break  # the prefix arr[0..left] is no longer sorted
            while right < n and arr[right] < arr[left]:
                right += 1  # the suffix must start at a value >= arr[left]
            best = min(best, right - left - 1)  # remove arr[left+1 .. right-1]
        return best
