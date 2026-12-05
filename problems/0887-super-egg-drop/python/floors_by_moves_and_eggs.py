class Solution:
    def superEggDrop(self, k: int, n: int) -> int:
        # floors[e]: the largest number of floors that can be resolved with e eggs and the moves made so far
        floors = [0] * (k + 1)
        moves = 0
        while floors[k] < n:
            moves += 1
            for e in range(k, 0, -1):
                # one drop: if it breaks, e - 1 eggs handle the floors below; if not, e eggs handle those above
                floors[e] += floors[e - 1] + 1
        return moves
