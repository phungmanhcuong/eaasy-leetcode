class Solution:
    def kItemsWithMaximumSum(self, numOnes: int, numZeros: int, numNegOnes: int, k: int) -> int:
        if k <= numOnes:
            return k  # only 1s
        if k <= numOnes + numZeros:
            return numOnes  # all 1s, then 0s
        return numOnes - (k - numOnes - numZeros)  # the rest must be -1s
