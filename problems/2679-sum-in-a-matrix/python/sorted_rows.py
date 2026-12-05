class Solution:
    def matrixSum(self, nums: List[List[int]]) -> int:
        rows = [sorted(r) for r in nums]  # round k takes the k-th largest of each row
        return sum(max(col) for col in zip(*rows))  # the biggest number removed in each round
