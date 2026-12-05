class Solution:
    def countSpecialIntegers(self, nums: List[int]) -> int:
        where = defaultdict(list)
        for i, x in enumerate(nums):
            where[x].append(i)
        return sum(1 for p in where.values() if len(p) == 3 and p[1] - p[0] == p[2] - p[1])  # three copies, equal gaps
