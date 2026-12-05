class Solution:
    def maxNumberOfFamilies(self, n: int, reservedSeats: List[List[int]]) -> int:
        taken = defaultdict(int)  # row -> bitmask of reserved seats
        for row, seat in reservedSeats:
            taken[row] |= 1 << seat
        left, right, middle = 0b0000111100, 0b1111000000, 0b0011110000  # seats 2-5, 6-9, 4-7
        families = 2 * (n - len(taken))  # a row with no reservation fits two families
        for mask in taken.values():
            free_left, free_right = not mask & left, not mask & right
            if free_left and free_right:
                families += 2
            elif free_left or free_right or not mask & middle:
                families += 1
        return families
