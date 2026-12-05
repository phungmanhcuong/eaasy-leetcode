class Solution:
    def findLongestChain(self, pairs: List[List[int]]) -> int:
        length = 0
        last_end = -inf
        for start, end in sorted(pairs, key=lambda p: p[1]):  # smallest second number first
            if start > last_end:  # strictly after the last pair of the chain
                length += 1
                last_end = end
        return length
