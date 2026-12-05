class Solution:
    def __init__(self, n: int, blacklist: List[int]):
        self.allowed = n - len(blacklist)  # how many numbers may be returned
        blocked = set(blacklist)
        self.remap = {}  # blacklisted number below the cut -> allowed number above it
        spare = self.allowed  # candidates in the tail [allowed, n)
        for b in blacklist:
            if b < self.allowed:  # b can be drawn: give it a stand-in from the tail
                while spare in blocked:
                    spare += 1
                self.remap[b] = spare
                spare += 1

    def pick(self) -> int:
        r = random.randrange(self.allowed)
        return self.remap.get(r, r)
