class Solution:
    def mergeSimilarItems(self, items1: List[List[int]], items2: List[List[int]]) -> List[List[int]]:
        weight = Counter()
        for value, w in items1 + items2:
            weight[value] += w
        return [[v, weight[v]] for v in sorted(weight)]  # in increasing value order
