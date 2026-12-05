class Solution:
    def threeSumMulti(self, arr: List[int], target: int) -> int:
        count = Counter(arr)
        total = 0
        for x in range(101):
            for y in range(x, 101):
                z = target - x - y
                if z < y or z > 100:
                    continue  # keep x <= y <= z so that every value triple is seen once
                cx, cy, cz = count[x], count[y], count[z]
                if x == y == z:
                    total += cx * (cx - 1) * (cx - 2) // 6  # three out of the same value
                elif x == y:
                    total += cx * (cx - 1) // 2 * cz  # two out of x, one z
                elif y == z:
                    total += cx * (cy * (cy - 1) // 2)  # one x, two out of y
                else:
                    total += cx * cy * cz
        return total % 1_000_000_007
