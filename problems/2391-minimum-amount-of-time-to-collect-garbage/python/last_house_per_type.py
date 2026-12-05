class Solution:
    def garbageCollection(self, garbage: List[str], travel: List[int]) -> int:
        reach = list(accumulate(travel, initial=0))  # reach[i]: driving time from house 0 to house i
        last = {}  # the last house with each kind of garbage
        for i, g in enumerate(garbage):
            for c in g:
                last[c] = i
        pickups = sum(len(g) for g in garbage)  # one minute per bag
        return pickups + sum(reach[i] for i in last.values())
