class Solution:
    def numberOfWeeks(self, milestones: List[int]) -> int:
        total, biggest = sum(milestones), max(milestones)
        rest = total - biggest
        return total if biggest <= rest + 1 else 2 * rest + 1  # the biggest needs a break between its weeks
