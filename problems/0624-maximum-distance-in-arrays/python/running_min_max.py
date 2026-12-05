class Solution:
    def maxDistance(self, arrays: List[List[int]]) -> int:
        min_so_far = arrays[0][0]  # smallest first element among the earlier arrays
        max_so_far = arrays[0][-1]  # largest last element among them
        best = 0
        for a in arrays[1:]:
            # pair this array with an EARLIER one: the two numbers always come from different arrays
            best = max(best, a[-1] - min_so_far, max_so_far - a[0])
            min_so_far = min(min_so_far, a[0])
            max_so_far = max(max_so_far, a[-1])
        return best
