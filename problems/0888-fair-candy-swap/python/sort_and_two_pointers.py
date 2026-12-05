class Solution:
    def fairCandySwap(self, aliceSizes: List[int], bobSizes: List[int]) -> List[int]:
        a, b = sorted(aliceSizes), sorted(bobSizes)
        delta = (sum(a) - sum(b)) // 2
        i = j = 0
        while i < len(a) and j < len(b):
            diff = a[i] - b[j]
            if diff == delta:
                return [a[i], b[j]]
            if diff < delta:
                i += 1  # Alice's box is too small relative to Bob's
            else:
                j += 1
        return []
