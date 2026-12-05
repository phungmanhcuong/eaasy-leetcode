class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        odd = set()  # values seen an odd number of times so far
        for x in nums:
            if x in odd:
                odd.remove(x)  # second sighting
            else:
                odd.add(x)
        return odd.pop()
