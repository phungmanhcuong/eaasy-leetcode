class Solution:
    def canReach(self, s: str, minJump: int, maxJump: int) -> bool:
        n = len(s)
        ok = [False] * n  # ok[i]: index i can be reached
        ok[0] = True
        in_window = 0  # reachable indexes in [i - maxJump, i - minJump]
        for i in range(1, n):
            if i - minJump >= 0 and ok[i - minJump]:
                in_window += 1  # enters the window
            if i - maxJump - 1 >= 0 and ok[i - maxJump - 1]:
                in_window -= 1  # leaves the window
            ok[i] = s[i] == "0" and in_window > 0
        return ok[-1]
