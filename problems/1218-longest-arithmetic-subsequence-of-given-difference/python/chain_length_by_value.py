class Solution:
    def longestSubsequence(self, arr: List[int], difference: int) -> int:
        chain = {}  # value -> longest chain seen so far that ends with it
        for x in arr:
            chain[x] = chain.get(x - difference, 0) + 1  # extend the chain of the required predecessor
        return max(chain.values())
