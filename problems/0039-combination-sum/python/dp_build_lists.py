class Solution:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:
        # ways[s]: every combination with sum s that uses only the candidates handled so far
        ways = [[] for _ in range(target + 1)]
        ways[0] = [[]]  # one way to reach 0: take nothing
        for c in candidates:  # candidate in the outer loop: each combination is built in one order only
            for s in range(c, target + 1):
                ways[s] += [prev + [c] for prev in ways[s - c]]
        return ways[target]
