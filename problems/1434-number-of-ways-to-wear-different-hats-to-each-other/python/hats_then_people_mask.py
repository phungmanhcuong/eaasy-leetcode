class Solution:
    def numberWays(self, hats: List[List[int]]) -> int:
        mod = 1_000_000_007
        n = len(hats)
        liked_by = defaultdict(list)  # hat -> people who like it
        for p, hs in enumerate(hats):
            for h in hs:
                liked_by[h].append(p)
        ways = [0] * (1 << n)  # ways[mask]: assignments where exactly the people in mask have hats
        ways[0] = 1
        for h in range(1, 41):
            # go through masks from high to low so each hat is given at most once
            for mask in range((1 << n) - 1, -1, -1):
                for p in liked_by[h]:
                    if mask >> p & 1:
                        ways[mask] = (ways[mask] + ways[mask ^ (1 << p)]) % mod  # hat h goes to person p
        return ways[-1]
