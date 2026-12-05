class Solution:
    def findRotateSteps(self, ring: str, key: str) -> int:
        n = len(ring)
        positions = defaultdict(list)  # positions of each letter on the ring
        for i, c in enumerate(ring):
            positions[c].append(i)
        # cost[p]: fewest rotation steps so far with ring position p at the top (only for the last key letter)
        cost = {0: 0}  # before the first letter the ring is at position 0
        for c in key:
            nxt = {}
            for p in positions[c]:
                nxt[p] = min(
                    steps + min(abs(p - q), n - abs(p - q))  # rotate either way round
                    for q, steps in cost.items()
                )
            cost = nxt
        return min(cost.values()) + len(key)  # one button press per letter
