class Solution:
    def distance(self, nums: List[int]) -> List[int]:
        groups = defaultdict(list)  # value -> its indexes, in order
        for i, x in enumerate(nums):
            groups[x].append(i)
        res = [0] * len(nums)
        for idx in groups.values():
            total, before = sum(idx), 0  # before: sum of the indexes to the left in this group
            for k, i in enumerate(idx):
                after = total - before - i
                res[i] = (k * i - before) + (after - (len(idx) - 1 - k) * i)
                before += i
        return res
