class Solution:
    _distance = None  # moves needed from every solvable board, computed once

    def slidingPuzzle(self, board: List[List[int]]) -> int:
        if Solution._distance is None:
            neighbours = ((1, 3), (0, 2, 4), (1, 5), (0, 4), (1, 3, 5), (2, 4))
            # moves are reversible: the distance from the goal equals the distance to the goal
            distance = {"123450": 0}
            queue = deque(["123450"])
            while queue:
                cur = queue.popleft()
                zero = cur.index("0")
                for nxt in neighbours[zero]:
                    chars = list(cur)
                    chars[zero], chars[nxt] = chars[nxt], "0"
                    state = "".join(chars)
                    if state not in distance:
                        distance[state] = distance[cur] + 1
                        queue.append(state)
            Solution._distance = distance
        start = "".join(str(x) for row in board for x in row)
        return Solution._distance.get(start, -1)  # absent: the board cannot be solved
