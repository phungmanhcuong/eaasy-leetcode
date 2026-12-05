class Solution:
    def canCompleteCircuit(self, gas: List[int], cost: List[int]) -> int:
        n = len(gas)
        balance = 0  # fuel after leaving station i when starting from station 0 (may go negative)
        lowest, lowest_at = 0, -1  # the lowest balance seen, and the index after which it occurs
        for i in range(n):
            balance += gas[i] - cost[i]
            if balance < lowest:
                lowest, lowest_at = balance, i
        if balance < 0:
            return -1
        return (lowest_at + 1) % n  # start where the balance is at its minimum: it never goes lower again
