class Solution:
    def catMouseGame(self, graph: List[List[int]]) -> int:
        n = len(graph)
        # state (mouse, cat, turn): turn 0 = the mouse moves next, 1 = the cat moves next
        result = {}  # state -> 1 (mouse wins) or 2 (cat wins); absent = unknown, a draw if it stays so
        moves = {}  # moves of the player to move that are not yet known to be losing
        for m in range(n):
            for c in range(1, n):
                moves[m, c, 0] = len(graph[m])
                moves[m, c, 1] = sum(x != 0 for x in graph[c])  # the cat may not enter the hole
        queue = deque()
        for c in range(1, n):
            for t in (0, 1):
                result[0, c, t] = 1  # the mouse is in the hole
                result[c, c, t] = 2  # the cat is on the mouse
                queue.append((0, c, t))
                queue.append((c, c, t))

        def update(state: Tuple[int, int, int], child_result: int) -> None:
            if state in result:
                return
            mover = 1 if state[2] == 0 else 2  # who moves in this state
            if child_result == mover:
                result[state] = mover  # a winning move exists
            else:
                moves[state] -= 1
                if moves[state]:
                    return
                result[state] = child_result  # every move loses
            queue.append(state)

        while queue:
            m, c, t = queue.popleft()
            res = result[m, c, t]
            # the states from which one move leads here: the other player moved last
            if t == 0:  # the cat moved last, from some cell next to c
                for pc in graph[c]:
                    if pc != 0:
                        update((m, pc, 1), res)
            else:  # the mouse moved last, from some cell next to m
                for pm in graph[m]:
                    update((pm, c, 0), res)
        return result.get((1, 2, 0), 0)
