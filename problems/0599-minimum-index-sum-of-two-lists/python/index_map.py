class Solution:
    def findRestaurant(self, list1: List[str], list2: List[str]) -> List[str]:
        index_in_1 = {s: i for i, s in enumerate(list1)}
        res = []
        best = inf
        for j, s in enumerate(list2):
            if j > best:
                break  # beyond `best` no sum can win or tie
            i = index_in_1.get(s)
            if i is None:
                continue
            if i + j < best:
                best = i + j
                res = [s]  # a strictly smaller sum: the earlier answers are beaten
            elif i + j == best:
                res.append(s)
        return res
