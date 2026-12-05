class Solution:
    def longestSubsequence(self, nums: List[int]) -> int:
        best = 0
        for bit in range(30):
            tails = []  # tails[len - 1] = smallest end of an increasing run of that length
            for x in nums:
                if x >> bit & 1:  # only numbers with this bit
                    i = bisect_left(tails, x)  # strictly increasing
                    if i == len(tails):
                        tails.append(x)
                    else:
                        tails[i] = x
            best = max(best, len(tails))
        return best
