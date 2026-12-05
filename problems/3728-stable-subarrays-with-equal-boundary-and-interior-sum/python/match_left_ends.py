class Solution:
    def countStableSubarrays(self, capacity: List[int]) -> int:
        p = [0, *accumulate(capacity)]  # p[i]: sum of the first i numbers
        lefts = Counter()  # (value at l, p[l + 1]) -> how many l
        count = 0
        for r in range(2, len(capacity)):
            l = r - 2  # this left end is now far enough back
            lefts[(capacity[l], p[l + 1])] += 1
            count += lefts[(capacity[r], p[r] - capacity[r])]  # the sum between must equal capacity[r]
        return count
