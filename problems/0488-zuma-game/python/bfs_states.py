class Solution:
    def findMinStep(self, board: str, hand: str) -> int:
        def collapse(s: str) -> str:
            """Removes groups of three or more equal balls until none is left."""
            changed = True
            while changed:
                changed = False
                i = 0
                while i < len(s):
                    j = i
                    while j < len(s) and s[j] == s[i]:
                        j += 1
                    if j - i >= 3:
                        s = s[:i] + s[j:]
                        changed = True
                        break  # start again: the two sides may now form a new group
                    i = j
            return s

        start = (board, "".join(sorted(hand)))  # the order of the hand does not matter
        seen = {start}
        level = [start]
        steps = 0
        while level:
            steps += 1
            nxt = []
            for b, hd in level:
                for j, ball in enumerate(hd):
                    if j > 0 and hd[j - 1] == ball:
                        continue  # the same colour was already tried from this hand
                    rest = hd[:j] + hd[j + 1:]
                    for i in range(len(b) + 1):
                        if i > 0 and b[i - 1] == ball:
                            continue  # inserting after an equal ball gives the same board as inserting before it
                        joins = i < len(b) and b[i] == ball  # next to a ball of its colour
                        # between two equal balls of another colour
                        splits = 0 < i < len(b) and b[i - 1] == b[i] and b[i] != ball
                        if not joins and not splits:
                            continue
                        new_board = collapse(b[:i] + ball + b[i:])
                        if not new_board:
                            return steps
                        state = (new_board, rest)
                        if state not in seen:
                            seen.add(state)
                            nxt.append(state)
            level = nxt
        return -1
