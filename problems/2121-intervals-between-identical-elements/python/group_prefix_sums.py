class Solution:
    def getDistances(self, arr: List[int]) -> List[int]:
        groups = defaultdict(list)  # value -> its indexes, in order
        for i, x in enumerate(arr):
            groups[x].append(i)
        res = [0] * len(arr)
        for idx in groups.values():
            total, before = sum(idx), 0  # before: sum of the indexes to the left within the group
            for k, i in enumerate(idx):
                after = total - before - i  # sum of the indexes to the right
                right = len(idx) - k - 1
                res[i] = (k * i - before) + (after - right * i)
                before += i
        return res
