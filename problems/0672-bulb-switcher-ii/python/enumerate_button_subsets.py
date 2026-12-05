class Solution:
    def flipLights(self, n: int, presses: int) -> int:
        m = min(n, 6)  # the pattern of flips repeats every 6 bulbs
        buttons = [
            sum(1 << i for i in range(m)),  # all bulbs
            sum(1 << i for i in range(m) if i % 2 == 1),  # even-numbered bulbs 2, 4, 6
            sum(1 << i for i in range(m) if i % 2 == 0),  # odd-numbered bulbs 1, 3, 5
            sum(1 << i for i in range(m) if i % 3 == 0),  # bulbs 1, 4
        ]
        states = set()
        for subset in range(16):  # which buttons are pressed an odd number of times
            used = bin(subset).count("1")
            if used > presses or (presses - used) % 2:
                continue  # the spare presses must cancel in pairs
            state = 0
            for b in range(4):
                if subset >> b & 1:
                    state ^= buttons[b]
            states.add(state)
        return len(states)
