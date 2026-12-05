class Solution:
    def numberOfWays(self, corridor: str) -> int:
        mod = 1_000_000_007
        seats = [i for i, c in enumerate(corridor) if c == "S"]
        if not seats or len(seats) % 2:
            return 0  # every section needs exactly two seats
        ways = 1
        for i in range(2, len(seats), 2):  # the first seat of each new section
            ways = ways * (seats[i] - seats[i - 1]) % mod  # the divider fits in any gap between the sections
        return ways
