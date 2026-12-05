class Solution:
    def maxStudents(self, seats: List[List[str]]) -> int:
        n = len(seats[0])
        best = {0: 0}  # seating of the last row (bit mask) -> most students so far
        for row in seats:
            good = sum(1 << c for c, s in enumerate(row) if s == ".")  # seats that are not broken
            valid = [mask for mask in range(1 << n) if mask & ~good == 0 and mask & (mask << 1) == 0]
            nxt = {}
            for mask in valid:  # no broken seat, nobody side by side
                count = bin(mask).count("1")
                for above, total in best.items():
                    if mask & (above << 1) or mask & (above >> 1):
                        continue  # a student could copy from the row above, diagonally
                    if total + count > nxt.get(mask, -1):
                        nxt[mask] = total + count
            best = nxt
        return max(best.values())
