class Solution:
    def canPlaceFlowers(self, flowerbed: List[int], n: int) -> bool:
        room = 0
        zeros = 1  # a virtual empty plot before the bed: a run touching the border has one free side
        for x in flowerbed:
            if x == 0:
                zeros += 1
            else:
                room += (zeros - 1) // 2  # a run of L empty plots between two flowers holds (L - 1) // 2
                zeros = 0
        room += zeros // 2  # the last run is closed by a virtual empty plot after the bed
        return room >= n
