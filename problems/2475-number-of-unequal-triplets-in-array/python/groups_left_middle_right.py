class Solution:
    def unequalTriplets(self, nums: List[int]) -> int:
        n, before, triplets = len(nums), 0, 0
        for c in Counter(nums).values():  # this value plays the "middle" role among three different values
            triplets += before * c * (n - before - c)
            before += c
        return triplets
