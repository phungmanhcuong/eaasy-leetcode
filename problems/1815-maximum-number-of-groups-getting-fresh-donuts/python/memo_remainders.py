class Solution:
    def maxHappyGroups(self, batchSize: int, groups: List[int]) -> int:
        b = batchSize
        count = [0] * b  # how many groups have each remainder
        for g in groups:
            count[g % b] += 1
        happy = count[0]  # remainder 0: never spoil the batch for anyone
        count[0] = 0

        @cache
        def best(counts: tuple, left: int) -> int:
            """Most happy groups among `counts`, when `left` donuts of the current batch are already used."""
            result = 0
            for r in range(1, b):
                if counts[r]:
                    nxt = counts[:r] + (counts[r] - 1,) + counts[r + 1 :]
                    result = max(result, (left == 0) + best(nxt, (left + r) % b))  # happy if a fresh batch starts
            return result

        return happy + best(tuple(count), 0)
