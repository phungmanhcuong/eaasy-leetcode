class Solution:
    def canPlaceFlowers(self, flowerbed: List[int], n: int) -> bool:
        bed = flowerbed[:]
        planted = 0
        for i in range(len(bed)):
            left_free = i == 0 or bed[i - 1] == 0  # the border counts as a free neighbour
            right_free = i == len(bed) - 1 or bed[i + 1] == 0
            if bed[i] == 0 and left_free and right_free:
                bed[i] = 1  # planting as early as possible never costs a later place
                planted += 1
        return planted >= n
