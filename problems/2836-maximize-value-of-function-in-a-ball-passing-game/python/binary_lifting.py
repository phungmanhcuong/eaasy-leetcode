class Solution:
    def getMaxFunctionValue(self, receiver: List[int], k: int) -> int:
        n = len(receiver)
        nxt = receiver[:]  # where the ball is after 2^j passes (starting with j = 0)
        gain = receiver[:]  # the sum of the ids it lands on in those passes
        at = list(range(n))  # current player for each start
        total = list(range(n))  # running sum for each start (the start counts too)
        while k:
            if k & 1:  # use the current 2^j jump for this bit of k
                for s in range(n):
                    total[s] += gain[at[s]]
                    at[s] = nxt[at[s]]
            k >>= 1
            if k:  # double the jump: two halves in a row
                gain = [gain[i] + gain[nxt[i]] for i in range(n)]
                nxt = [nxt[nxt[i]] for i in range(n)]
        return max(total)
