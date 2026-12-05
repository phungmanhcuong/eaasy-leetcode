class Solution:
    def arrayRankTransform(self, arr: List[int]) -> List[int]:
        rank = {x: i for i, x in enumerate(sorted(set(arr)), 1)}  # equal values share a rank
        return [rank[x] for x in arr]
