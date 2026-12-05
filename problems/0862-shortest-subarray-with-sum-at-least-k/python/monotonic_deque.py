class Solution:
    def shortestSubarray(self, nums: List[int], k: int) -> int:
        n = len(nums)
        prefix = list(accumulate(nums, initial=0))
        best = n + 1
        starts = deque()  # candidate start indices; their prefix sums increase
        for end in range(n + 1):
            # a start that already works with this end can never do better with a later end: use it and drop it
            while starts and prefix[end] - prefix[starts[0]] >= k:
                best = min(best, end - starts.popleft())
            # a later start with a smaller-or-equal prefix sum beats the starts at the back
            while starts and prefix[starts[-1]] >= prefix[end]:
                starts.pop()
            starts.append(end)
        return -1 if best > n else best
