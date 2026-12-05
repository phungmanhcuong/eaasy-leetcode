class Solution:
    def openLock(self, deadends: List[str], target: str) -> int:
        dead = set(deadends)
        if "0000" in dead or target in dead:
            return -1
        if target == "0000":
            return 0
        front, other = {"0000"}, {target}  # the frontier being expanded, and the opposite one
        seen = dead | front | other
        turns = 0
        while front:
            if len(front) > len(other):  # always grow the smaller side
                front, other = other, front
            turns += 1
            nxt = set()
            for cur in front:
                for w in range(4):
                    digit = int(cur[w])
                    for step in (-1, 1):
                        state = cur[:w] + str((digit + step) % 10) + cur[w + 1:]
                        if state in other:
                            return turns  # the two searches meet
                        if state not in seen:
                            seen.add(state)
                            nxt.add(state)
            front = nxt
        return -1
