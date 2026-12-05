class Solution:
    def prisonAfterNDays(self, cells: List[int], n: int) -> List[int]:
        seen_at = {}  # state -> days left when it was seen
        state = tuple(cells)
        while n > 0:
            if state in seen_at:
                n %= seen_at[state] - n  # the states repeat with this period: skip all complete cycles
                if n == 0:
                    break
            seen_at[state] = n
            # occupied tomorrow iff both neighbours are equal today; the two end cells become empty
            state = (0,) + tuple(int(state[i - 1] == state[i + 1]) for i in range(1, 7)) + (0,)
            n -= 1
        return list(state)
