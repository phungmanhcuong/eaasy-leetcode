class Solution:
    def minOperations(self, boxes: str) -> List[int]:
        n = len(boxes)
        res = [0] * n
        for order in (range(n), range(n - 1, -1, -1)):  # balls from the left, then from the right
            balls = moves = 0
            for i in order:
                res[i] += moves
                balls += int(boxes[i])
                moves += balls  # each of them is one step further from the next box
        return res
