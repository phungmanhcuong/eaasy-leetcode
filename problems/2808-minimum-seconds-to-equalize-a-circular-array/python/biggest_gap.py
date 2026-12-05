class Solution:
    def minimumSeconds(self, nums: List[int]) -> int:
        n = len(nums)
        where = defaultdict(list)
        for i, v in enumerate(nums):
            where[v].append(i)
        best = n
        for idx in where.values():
            gaps = [b - a for a, b in zip(idx, idx[1:])] + [idx[0] + n - idx[-1]]  # last gap wraps around
            best = min(best, max(gaps) // 2)  # each gap fills from both sides
        return best
