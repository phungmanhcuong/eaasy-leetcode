class Solution:
    def findOriginalArray(self, changed: List[int]) -> List[int]:
        if len(changed) % 2:
            return []
        left = Counter(changed)  # numbers not yet used
        res = []
        for x in sorted(changed):
            if left[x] == 0:
                continue  # already used as someone's double
            left[x] -= 1  # x is an original: its double must exist
            if left[2 * x] == 0:
                return []
            left[2 * x] -= 1
            res.append(x)
        return res
