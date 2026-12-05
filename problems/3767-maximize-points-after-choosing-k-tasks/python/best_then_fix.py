class Solution:
    def maxPoints(self, technique1: List[int], technique2: List[int], k: int) -> int:
        total = sum(max(a, b) for a, b in zip(technique1, technique2))  # each task's better technique
        using_one = sum(1 for a, b in zip(technique1, technique2) if a >= b)
        losses = sorted(b - a for a, b in zip(technique1, technique2) if a < b)  # cost of switching to technique 1
        return total - sum(losses[:max(0, k - using_one)])  # switch the cheapest ones
