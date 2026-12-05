class Solution:
    def longestMountain(self, arr: List[int]) -> int:
        n = len(arr)
        up = [0] * n  # up[i]: strictly rising steps that end at i
        down = [0] * n  # down[i]: strictly falling steps that start at i
        for i in range(1, n):
            if arr[i - 1] < arr[i]:
                up[i] = up[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if arr[i] > arr[i + 1]:
                down[i] = down[i + 1] + 1
        # a real peak has both a way up and a way down
        return max((u + d + 1 for u, d in zip(up, down) if u and d), default=0)
