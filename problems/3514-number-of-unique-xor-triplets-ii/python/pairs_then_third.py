class Solution:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        vals = set(nums)  # repeats add nothing new
        pair = {a ^ b for a in vals for b in vals}  # includes a ^ a = 0
        return len({p ^ x for p in pair for x in vals})  # add the third number
