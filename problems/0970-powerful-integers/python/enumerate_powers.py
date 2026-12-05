class Solution:
    def powerfulIntegers(self, x: int, y: int, bound: int) -> List[int]:
        found = set()
        a = 1
        while a < bound:
            b = 1
            while a + b <= bound:
                found.add(a + b)
                if y == 1:
                    break  # 1^j is always 1
                b *= y
            if x == 1:
                break  # 1^i is always 1
            a *= x
        return list(found)
