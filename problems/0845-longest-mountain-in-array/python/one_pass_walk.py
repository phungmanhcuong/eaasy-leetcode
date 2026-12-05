class Solution:
    def longestMountain(self, arr: List[int]) -> int:
        n = len(arr)
        best = 0
        i = 0
        while i + 1 < n:
            start = i
            while i + 1 < n and arr[i] < arr[i + 1]:
                i += 1  # climb
            peak = i
            while i + 1 < n and arr[i] > arr[i + 1]:
                i += 1  # descend
            if start < peak < i:
                best = max(best, i - start + 1)  # both a way up and a way down
            if i == start:
                i += 1  # a flat step: nothing moved, skip it
            # otherwise i is the foot of this mountain and may be the foot of the next one
        return best
