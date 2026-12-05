class Solution:
    def maximumSum(self, arr: List[int]) -> int:
        n = len(arr)
        ending_at = arr[:]  # best subarray sum ending exactly at i
        for i in range(1, n):
            ending_at[i] = max(ending_at[i - 1], 0) + arr[i]
        starting_at = arr[:]  # best subarray sum starting exactly at i
        for i in range(n - 2, -1, -1):
            starting_at[i] = max(starting_at[i + 1], 0) + arr[i]
        best = max(ending_at)  # no deletion
        for i in range(1, n - 1):
            best = max(best, ending_at[i - 1] + starting_at[i + 1])  # delete position i, join both sides
        return best
