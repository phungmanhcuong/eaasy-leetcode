class Solution:
    def singleNumber(self, nums: List[int]) -> List[int]:
        odd = set()  # values seen an odd number of times so far
        for x in nums:
            odd ^= {x}  # symmetric difference: add if absent, remove if present
        return list(odd)
