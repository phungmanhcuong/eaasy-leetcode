class Solution:
    def assignElements(self, groups: List[int], elements: List[int]) -> List[int]:
        max_g = max(groups)
        owner = [-1] * (max_g + 1)  # owner[v]: smallest element index that divides v
        done = set()
        for j, e in enumerate(elements):
            if e > max_g or e in done:
                continue  # a repeated value: its first index already marked everything
            done.add(e)
            for v in range(e, max_g + 1, e):
                if owner[v] == -1:
                    owner[v] = j
        return [owner[g] for g in groups]
