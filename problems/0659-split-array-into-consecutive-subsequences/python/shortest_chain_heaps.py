class Solution:
    def isPossible(self, nums: List[int]) -> bool:
        # for each value v: the lengths of the subsequences that currently end at v, as a min-heap
        ending_at = defaultdict(list)
        for x in nums:
            if ending_at[x - 1]:
                length = heappop(ending_at[x - 1]) + 1  # extend the shortest one: it needs the help most
            else:
                length = 1
            heappush(ending_at[x], length)
        return all(lengths[0] >= 3 for lengths in ending_at.values() if lengths)
