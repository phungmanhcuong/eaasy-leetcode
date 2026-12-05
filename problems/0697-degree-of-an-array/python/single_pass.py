class Solution:
    def findShortestSubArray(self, nums: List[int]) -> int:
        count = defaultdict(int)
        first = {}
        degree = best = 0
        for i, x in enumerate(nums):
            first.setdefault(x, i)
            count[x] += 1
            span = i - first[x] + 1  # from the first copy to this one
            if count[x] > degree:
                degree, best = count[x], span  # a new highest frequency: its span replaces the answer
            elif count[x] == degree:
                best = min(best, span)
        return best
