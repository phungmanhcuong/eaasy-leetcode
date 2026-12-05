class Solution:
    def canReorderDoubled(self, arr: List[int]) -> bool:
        count = Counter(arr)
        for x in sorted(count, key=abs):
            need = count[x]  # copies of x not used as somebody's double
            if need == 0:
                continue
            if x == 0:
                if need % 2:
                    return False  # zeros can only pair with each other
                continue
            if count[2 * x] < need:
                return False  # x has the smallest magnitude left: it can only be the "half" of a pair
            count[2 * x] -= need
        return True
