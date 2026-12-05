class Solution:
    def slidingPuzzle(self, board: List[List[int]]) -> int:
        # neighbours[i]: the positions adjacent to position i in the 2 x 3 board written row by row
        neighbours = ((1, 3), (0, 2, 4), (1, 5), (0, 4), (1, 3, 5), (2, 4))
        start = "".join(str(x) for row in board for x in row)
        goal = "123450"
        seen = {start}
        queue = deque([(start, 0)])
        while queue:
            cur, moves = queue.popleft()
            if cur == goal:
                return moves
            zero = cur.index("0")
            for nxt in neighbours[zero]:
                chars = list(cur)
                chars[zero], chars[nxt] = chars[nxt], "0"  # slide the neighbouring tile into the blank
                state = "".join(chars)
                if state not in seen:
                    seen.add(state)
                    queue.append((state, moves + 1))
        return -1
