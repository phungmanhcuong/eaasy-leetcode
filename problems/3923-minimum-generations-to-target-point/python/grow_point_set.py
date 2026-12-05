class Solution:
    def minGenerations(self, points: List[List[int]], target: List[int]) -> int:
        have = {tuple(p) for p in points}
        goal = tuple(target)
        gen = 0
        while goal not in have:
            pts = list(have)
            made = set()
            for i in range(len(pts)):
                for j in range(i + 1, len(pts)):  # two different points
                    a, b = pts[i], pts[j]
                    c = ((a[0] + b[0]) // 2, (a[1] + b[1]) // 2, (a[2] + b[2]) // 2)
                    if c not in have:
                        made.add(c)
            if not made:
                return -1  # nothing new: the target can never appear
            have |= made  # the new generation is available from now on
            gen += 1
        return gen
