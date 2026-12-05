class Solution:
    def lengthOfLIS(self, nums: List[int]) -> int:
        tails = []  # tails[k]: smallest last value of an increasing subsequence of length k + 1
        for x in nums:
            pos = bisect_left(tails, x)  # first position whose tail is >= x
            if pos == len(tails):
                tails.append(x)  # x is larger than every tail: a longer subsequence exists now
            else:
                tails[pos] = x  # x becomes a better (smaller) tail for length pos + 1
        return len(tails)
