class Solution:
    def countSpecialIntegers(self, nums: List[int]) -> int:
        where = defaultdict(list)
        for i, x in enumerate(nums):
            where[x].append(i)
        return sum(1 for p in where.values()
                   if len(p) >= 3 and len({b - a for a, b in zip(p, p[1:])}) == 1)  # one gap size only
