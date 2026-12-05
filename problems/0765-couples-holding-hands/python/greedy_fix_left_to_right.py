class Solution:
    def minSwapsCouples(self, row: List[int]) -> int:
        seats = row[:]
        at = {person: i for i, person in enumerate(seats)}  # where each person currently sits
        swaps = 0
        for i in range(0, len(seats), 2):
            partner = seats[i] ^ 1  # couples are (0,1), (2,3), ...: flip the lowest bit
            if seats[i + 1] == partner:
                continue
            j = at[partner]  # bring the partner next to seats[i]
            moved = seats[i + 1]
            seats[j], at[moved] = moved, j
            seats[i + 1], at[partner] = partner, i + 1
            swaps += 1
        return swaps
