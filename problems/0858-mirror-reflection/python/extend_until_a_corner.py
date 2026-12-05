class Solution:
    def mirrorReflection(self, p: int, q: int) -> int:
        crossings, height = 1, q  # after each crossing of the room the ray has climbed q more
        while height % p:
            crossings += 1
            height += q
        floors = height // p  # how many room heights were climbed
        if crossings % 2 == 0:
            return 2
        return 0 if floors % 2 == 0 else 1
