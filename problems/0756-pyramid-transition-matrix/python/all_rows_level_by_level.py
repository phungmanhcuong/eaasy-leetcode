class Solution:
    def pyramidTransition(self, bottom: str, allowed: List[str]) -> bool:
        tops = defaultdict(list)
        for left, right, top in allowed:
            tops[left, right].append(top)
        level = {bottom}
        for _ in range(len(bottom) - 1):
            above = set()  # every row that can stand on some row of this level
            for row in level:
                partial = [""]
                for a, b in zip(row, row[1:]):
                    partial = [p + c for p in partial for c in tops[a, b]]
                    if not partial:
                        break
                above.update(partial)
            if not above:
                return False
            level = above
        return True
