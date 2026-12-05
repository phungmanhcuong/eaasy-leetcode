class Solution:
    def findPairs(self, nums: List[int], k: int) -> int:
        count = Counter(nums)
        if k == 0:
            return sum(c >= 2 for c in count.values())  # a pair (x, x) needs two copies
        return sum(x + k in count for x in count)  # the pair (x, x + k), counted from its smaller member only
