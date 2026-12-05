class Solution:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        i, j = 0, len(plants) - 1
        a, b = capacityA, capacityB
        refills = 0
        while i < j:
            if a < plants[i]:
                a, refills = capacityA, refills + 1
            a -= plants[i]
            if b < plants[j]:
                b, refills = capacityB, refills + 1
            b -= plants[j]
            i, j = i + 1, j - 1
        if i == j and max(a, b) < plants[i]:
            refills += 1  # the middle plant: the fuller can (Alice on a tie) must be refilled
        return refills
