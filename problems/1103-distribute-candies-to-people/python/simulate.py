class Solution:
    def distributeCandies(self, candies: int, num_people: int) -> List[int]:
        res = [0] * num_people
        gift = 1  # the size of the next gift
        i = 0
        while candies > 0:
            given = min(gift, candies)  # the last person gets what is left
            res[i] += given
            candies -= given
            gift += 1
            i = (i + 1) % num_people
        return res
