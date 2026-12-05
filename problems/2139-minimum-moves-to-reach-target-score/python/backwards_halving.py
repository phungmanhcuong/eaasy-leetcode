class Solution:
    def minMoves(self, target: int, maxDoubles: int) -> int:
        moves = 0
        while target > 1 and maxDoubles:
            if target % 2:
                target -= 1  # an odd number can only come from +1
            else:
                target //= 2  # halving saves the most steps when the number is biggest
                maxDoubles -= 1
            moves += 1
        return moves + (target - 1)  # no doubles left: count down one by one
