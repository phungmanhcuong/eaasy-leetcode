class Solution:
    def findMinMoves(self, machines: List[int]) -> int:
        total, n = sum(machines), len(machines)
        if total % n:
            return -1
        target = total // n
        moves = 0
        balance = 0  # surplus of the machines up to here: it must cross the boundary to the right (or come in)
        for x in machines:
            surplus = x - target
            balance += surplus
            # |balance| dresses must cross this boundary, one per move;
            # a machine with a surplus can pass on only one dress per move, whichever way it goes
            moves = max(moves, abs(balance), surplus)
        return moves
