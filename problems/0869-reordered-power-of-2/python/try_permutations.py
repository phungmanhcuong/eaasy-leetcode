class Solution:
    def reorderedPowerOf2(self, n: int) -> bool:
        for arrangement in set(permutations(str(n))):
            if arrangement[0] == "0":
                continue  # no leading zero
            value = int("".join(arrangement))
            if value & (value - 1) == 0:  # a power of two has a single set bit
                return True
        return False
