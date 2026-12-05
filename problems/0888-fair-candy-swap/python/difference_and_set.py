class Solution:
    def fairCandySwap(self, aliceSizes: List[int], bobSizes: List[int]) -> List[int]:
        delta = (sum(aliceSizes) - sum(bobSizes)) // 2  # Alice's box must exceed the one she receives by this
        bob = set(bobSizes)
        for x in aliceSizes:
            if x - delta in bob:
                return [x, x - delta]
        return []
